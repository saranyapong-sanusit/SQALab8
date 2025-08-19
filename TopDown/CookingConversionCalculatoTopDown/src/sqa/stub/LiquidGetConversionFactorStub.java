package sqa.stub;

import sqa.main.LiquidVolumeConverter;

public class LiquidGetConversionFactorStub extends LiquidVolumeConverter{

	//cup to ml
	@Override
	public double getConversionFactor(String fromUnit, String toUnit) {
		return 250;
	}
}
