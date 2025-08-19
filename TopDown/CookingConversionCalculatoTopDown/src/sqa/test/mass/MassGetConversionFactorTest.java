package sqa.test.mass;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import sqa.main.MassConverter;

class MassGetConversionFactorTest {

	//kg to pound
	@Test
	public void testKilogramToPound() {
		MassConverter converter = new MassConverter();
		double expected = 2.205;
		assertEquals(expected,converter.getConversionFactor("kilogram", "pound"));
	}

}
