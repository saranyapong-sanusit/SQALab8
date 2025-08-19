package sqa.stub;

import sqa.main.LiquidVolumeConverter;

public class LiquidVolumeConverterStub extends LiquidVolumeConverter{

	//2oz to ml
	@Override 
	public double convert(double value, String fromUnit, String toUnit) {
		return 29.574*2;
	}
}
