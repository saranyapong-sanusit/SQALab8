package sqa.stub;

import sqa.main.MassConverter;

public class MassConverterStub extends MassConverter{
	
	//2tablespoon to gram
	@Override
	public double convert(double value, String fromunit, String toUnit) {
		return 8*2;
	}

}
