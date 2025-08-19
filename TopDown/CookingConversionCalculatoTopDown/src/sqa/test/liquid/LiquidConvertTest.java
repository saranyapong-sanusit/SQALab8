package sqa.test.liquid;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import sqa.stub.LiquidGetConversionFactorStub;

class LiquidConvertTest {

	@Test
	public void test_4cup_to_1000ml() {
		LiquidGetConversionFactorStub stub = new LiquidGetConversionFactorStub();
		double expectedResult = 1000;
		assertEquals(expectedResult,stub.convert(4, "cup", "ml"));
	}

}
