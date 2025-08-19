package sqa.test.mass;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import sqa.stub.MassGetConversionFactorStub;

class MassConvertTest {

	@Test
	public void test_7pound_to_3_178kg() {
		MassGetConversionFactorStub stub = new MassGetConversionFactorStub();
		double expected = 3.178;
		assertEquals(expected, stub.convert(7, "pound", "kilogram"));
	}

}
