package sqa.stub;

import sqa.main.MassConverter;

public class MassGetConversionFactorStub extends MassConverter{

	//pound to kg
	@Override
	public double getConversionFactor(String fromUnit, String toUnit) {
		return 0.454;
	}
}
