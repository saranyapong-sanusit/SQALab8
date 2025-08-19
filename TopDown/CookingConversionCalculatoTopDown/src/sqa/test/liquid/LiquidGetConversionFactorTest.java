package sqa.test.liquid;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import sqa.main.LiquidVolumeConverter;

class LiquidGetConversionFactorTest {

	//tablespoon to ml
	@Test
	public void testTablespoonToMl() {
		LiquidVolumeConverter converter = new LiquidVolumeConverter();
		double expected = 15;
		assertEquals(expected, converter.getConversionFactor("tablespoon", "ml"));
	}

}
