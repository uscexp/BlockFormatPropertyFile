# AGENTS.md – BlockFormatPropertyFile

## Project Purpose
Java library for a hierarchical, block-style property file format (`.bfpf`) with optional schema validation (`.bfps`). Licensed under LGPL-3.0.

## Build & Test
```bash
mvn clean install          # build + run tests
mvn test                   # tests only (JUnit 5 / Jupiter, Mockito)
mvn install -P release     # release build (GPG signing, sources, javadoc)
```
Tests must match `**/*Test.java` or `**/*Tests.java`; classes named `Abstract*` or `AllTests` are excluded by Surefire.
Test imports should use `org.junit.jupiter.api.*`; legacy `@Test(expected=...)` has been migrated to `assertThrows(...)`.

## Architecture: 3-Stage Pipeline
```
.bfpf file  →  PropertyFileParser (PEG/parboiled)  →  AST nodes  →  PropertyFileInterpreter  →  PropertyFile object
                                                                                                        ↓
.bfps file  →  PropertyFileValidation  ←─────────────────────────────────────────────────────────  (optional)
```

| Layer | Key Class | Location |
|-------|-----------|----------|
| Grammar | `PropertyFile.peg` | `src/main/resources/` |
| Parser | `PropertyFileParser` | `parser/` |
| AST nodes | `Ast*TreeNode` classes | `parser/` |
| Interpreter | `PropertyFileInterpreter` (singleton) | `interpreter/` |
| Data model | `PropertyStruct` / `PropertyFile` | package root |
| Schema validation | `PropertyFileValidation` | `schemavalidation/` |
| Dot-notation access | `DotNotationAccessor` | `dotnotation/` |

## File Formats

**`.bfpf` property file:**
```
TypeName elementName {
  varname1 = 10.0;
  varname2 = "text";
  varname3 = {{ { nested = 1; }, { nested = 2; } }};   // array of structs
  inner { sub_var = true; }                             // inline nested struct
}
```
Dates use angle-bracket syntax: `<2024-01-15>`. Comments: `//` and `/* */`.

**`.bfps` schema file** mirrors `.bfpf` structure; values are validation patterns:
```
TypeName type {
  varname1 = "double:[+-]?([0-9]*[.])?[0-9]+";  // type-prefixed regex
  varname2 = "string?";                           // trailing ? = optional
}
```
Supported type prefixes: `string`, `long`, `double`, `date`, `boolean`.

## Core API Pattern
```java
PropertyFile pf = new PropertyFile();
pf.load("path/to/file.bfpf", null);           // null = no schema
// or with schema:
pf.load("path/to/file.bfpf", "path/to/file.bfps");

List<PropertyStruct> structs = pf.getElements("TypeName");
Object val = structs.get(0).get("varname3[0].nested");  // dot-notation + array index
```

## Adding New Grammar / AST Nodes
1. Edit `src/main/resources/PropertyFile.peg` to add grammar rules.
2. Create a matching `Ast*TreeNode` in `parser/`; annotate with `@AstCommand` or `@AstValue` (parboiled.extension conventions).
3. Add the corresponding rule method in `PropertyFileParser`.
4. Update `PropertyFileInterpreter` / `PropertyStruct` if new data must be stored.

## Criteria Strategy Pattern
All query/filter conditions in `criteriastrategy/` implement `CriteriaStrategy`. Add new comparisons by implementing that interface; case-insensitive variants follow the `*NoCaseStrategy` naming convention. Used by `PropertyCondition` / `PropertyCriteria` / `PropertyCriteriaSequence`.

## Key Dependencies
- **`com.github.uscexp:parboiled.extension`** – PEG parser framework; drives `PropertyFileParser` and all `Ast*TreeNode` classes.
- **`com.github.uscexp:jDotNotation`** – base class for `DotNotationAccessor`; enables `element.field[index]` path navigation.
- **`org.junit.jupiter:junit-jupiter`** and **`org.mockito:mockito-junit-jupiter`** – current test stack for unit tests.
- **`com.google.guava:guava`** – replaces the legacy `guava-collections` artifact.
- `parboiled.extension` and `jDotNotation` are SNAPSHOT artifacts; they must be available in local Maven repo or configured snapshot repository.

## Important Notes
- `PropertyFileInterpreter` is a **singleton** – do not instantiate directly.
- `PropertyFile` extends `PropertyStruct`, so all struct-level accessors are available on the root object.
- Schema validation returns `ListMultimap<LogLevel, String>` (levels: `INFO`, `WARNING`, `ERROR` from `schemavalidation/LogLevel.java`); check for `ERROR` entries to determine validity.
- Compiler is currently configured via `maven-compiler-plugin` with `<release>26</release>` in `pom.xml`.

