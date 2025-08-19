package sqa.stub;

import sqa.main.TemperatureConverter;

public class TemperatureConverterStub extends TemperatureConverter {
	
	//2celsius to fahrenheit
	@Override
	public double convert(double value, String fromUnit, String toUnit) {
		return 35.6;
	}
}
