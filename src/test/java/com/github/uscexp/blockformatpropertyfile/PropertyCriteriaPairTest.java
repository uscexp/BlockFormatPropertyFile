package com.github.uscexp.blockformatpropertyfile;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PropertyCriteriaPairTest {

	private static final String OBJECT_KEY = "objectKey";
	private static final String INT_KEY = "intKey";
	private static final String STRING_KEY = "stringKey";
	private static final String STRING_VALUE = "string";
	private PropertyStruct propertyStruct;
	
	@BeforeEach
	public void setup() {
		propertyStruct = new PropertyStruct();
		propertyStruct.put(OBJECT_KEY, new Object());
		propertyStruct.put(STRING_KEY, STRING_VALUE);
		propertyStruct.put(INT_KEY, 1);
	}
	
	@Test
	public void testCompare() throws Exception {
		
		PropertyCriteriaPair propertyCriteriaSUT = new PropertyCriteriaPair(STRING_KEY, STRING_VALUE, PropertyCondition.EQUAL);
		propertyCriteriaSUT.extractValueToBeChecked(propertyStruct);
		
		assertTrue(propertyCriteriaSUT.compare());

		propertyCriteriaSUT = new PropertyCriteriaPair(STRING_KEY, "String", PropertyCondition.EQUAL_NOCASE);
		propertyCriteriaSUT.extractValueToBeChecked(propertyStruct);

		assertTrue(propertyCriteriaSUT.compare());
		
		propertyCriteriaSUT = new PropertyCriteriaPair(STRING_KEY, "String", PropertyCondition.NOT_EQUAL);
		propertyCriteriaSUT.extractValueToBeChecked(propertyStruct);
		
		assertTrue(propertyCriteriaSUT.compare());

		propertyCriteriaSUT = new PropertyCriteriaPair(STRING_KEY, "strink", PropertyCondition.NOT_EQUAL_NOCASE);
		propertyCriteriaSUT.extractValueToBeChecked(propertyStruct);

		assertTrue(propertyCriteriaSUT.compare());

		propertyCriteriaSUT = new PropertyCriteriaPair(STRING_KEY, "str", PropertyCondition.CONTAINS);
		propertyCriteriaSUT.extractValueToBeChecked(propertyStruct);

		assertTrue(propertyCriteriaSUT.compare());

		propertyCriteriaSUT = new PropertyCriteriaPair(STRING_KEY, "Str", PropertyCondition.CONTAINS_NOCASE);
		propertyCriteriaSUT.extractValueToBeChecked(propertyStruct);

		assertTrue(propertyCriteriaSUT.compare());

		propertyCriteriaSUT = new PropertyCriteriaPair(INT_KEY, 2, PropertyCondition.GREATER);
		propertyCriteriaSUT.extractValueToBeChecked(propertyStruct);

		assertTrue(propertyCriteriaSUT.compare());

		propertyCriteriaSUT = new PropertyCriteriaPair(INT_KEY, 1, PropertyCondition.GREATER_EQUAL);
		propertyCriteriaSUT.extractValueToBeChecked(propertyStruct);

		assertTrue(propertyCriteriaSUT.compare());

		propertyCriteriaSUT = new PropertyCriteriaPair(INT_KEY, 0, PropertyCondition.SMALLER);
		propertyCriteriaSUT.extractValueToBeChecked(propertyStruct);

		assertTrue(propertyCriteriaSUT.compare());

		propertyCriteriaSUT = new PropertyCriteriaPair(INT_KEY, 1, PropertyCondition.SMALLER_EQUAL);
		propertyCriteriaSUT.extractValueToBeChecked(propertyStruct);

		assertTrue(propertyCriteriaSUT.compare());
	}

	@Test
	public void testCompareClassCastException() throws Exception {
		assertThrows(ClassCastException.class, () -> {
			PropertyCriteriaPair propertyCriteriaSUT = new PropertyCriteriaPair(STRING_KEY, new Object(), PropertyCondition.EQUAL);
			propertyCriteriaSUT.extractValueToBeChecked(propertyStruct);
			propertyCriteriaSUT.compare();
		});
	}

	@Test
	public void testCompareErrorEqualNoCase() throws Exception {
		assertThrows(RuntimeException.class, () -> {
			PropertyCriteriaPair propertyCriteriaSUT = new PropertyCriteriaPair(OBJECT_KEY, new Object(), PropertyCondition.EQUAL_NOCASE);
			propertyCriteriaSUT.extractValueToBeChecked(propertyStruct);
			propertyCriteriaSUT.compare();
		});
	}

	@Test
	public void testCompareErrorNotEqualNoCase() throws Exception {
		assertThrows(RuntimeException.class, () -> {
			PropertyCriteriaPair propertyCriteriaSUT = new PropertyCriteriaPair(OBJECT_KEY, new Object(), PropertyCondition.NOT_EQUAL_NOCASE);
			propertyCriteriaSUT.extractValueToBeChecked(propertyStruct);
			propertyCriteriaSUT.compare();
		});
	}

	@Test
	public void testCompareErrorGreater() throws Exception {
		assertThrows(RuntimeException.class, () -> {
			PropertyCriteriaPair propertyCriteriaSUT = new PropertyCriteriaPair(OBJECT_KEY, new Object(), PropertyCondition.GREATER);
			propertyCriteriaSUT.extractValueToBeChecked(propertyStruct);
			propertyCriteriaSUT.compare();
		});
	}

	@Test
	public void testCompareErrorGreaterEqual() throws Exception {
		assertThrows(RuntimeException.class, () -> {
			PropertyCriteriaPair propertyCriteriaSUT = new PropertyCriteriaPair(OBJECT_KEY, new Object(), PropertyCondition.GREATER_EQUAL);
			propertyCriteriaSUT.extractValueToBeChecked(propertyStruct);
			propertyCriteriaSUT.compare();
		});
	}

	@Test
	public void testCompareErrorSmaller() throws Exception {
		assertThrows(RuntimeException.class, () -> {
			PropertyCriteriaPair propertyCriteriaSUT = new PropertyCriteriaPair(OBJECT_KEY, new Object(), PropertyCondition.SMALLER);
			propertyCriteriaSUT.extractValueToBeChecked(propertyStruct);
			propertyCriteriaSUT.compare();
		});
	}

	@Test
	public void testCompareErrorSmallerEqual() throws Exception {
		assertThrows(RuntimeException.class, () -> {
			PropertyCriteriaPair propertyCriteriaSUT = new PropertyCriteriaPair(OBJECT_KEY, new Object(), PropertyCondition.SMALLER_EQUAL);
			propertyCriteriaSUT.extractValueToBeChecked(propertyStruct);
			propertyCriteriaSUT.compare();
		});
	}

	@Test
	public void testCompareErrorContains() throws Exception {
		assertThrows(RuntimeException.class, () -> {
			PropertyCriteriaPair propertyCriteriaSUT = new PropertyCriteriaPair(OBJECT_KEY, new Object(), PropertyCondition.CONTAINS);
			propertyCriteriaSUT.extractValueToBeChecked(propertyStruct);
			propertyCriteriaSUT.compare();
		});
	}

	@Test
	public void testCompareErrorContainsNoCase() throws Exception {
		assertThrows(RuntimeException.class, () -> {
			PropertyCriteriaPair propertyCriteriaSUT = new PropertyCriteriaPair(OBJECT_KEY, new Object(), PropertyCondition.CONTAINS_NOCASE);
			propertyCriteriaSUT.extractValueToBeChecked(propertyStruct);
			propertyCriteriaSUT.compare();
		});
	}
}
