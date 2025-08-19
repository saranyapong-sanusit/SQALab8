package sqa.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import sqa.stub.LiquidVolumeConverterStub;
import sqa.stub.MassConverterStub;
import sqa.stub.TemperatureConverterStub;

class CookingConversionCalculatorTest {

	@Test
	public void testCookingConversionWithStubs() {
		LiquidVolumeConverterStub liqStub = new LiquidVolumeConverterStub();
		MassConverterStub massStub = new MassConverterStub();
		TemperatureConverterStub tempStub = new TemperatureConverterStub();
		assertEquals(29.574*2,liqStub.convert(2, "oz", "ml"));
		assertEquals(8*2,massStub.convert(2, "tablespoon", "gram"));
		assertEquals(35.6,tempStub.convert(2, "celsius", "fahrenheit"));
	}

}
