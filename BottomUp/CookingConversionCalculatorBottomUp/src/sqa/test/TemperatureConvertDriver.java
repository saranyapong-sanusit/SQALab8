package sqa.test;

// A driver to test convert function in TemperatureConverter

import sqa.main.TemperatureConverter;

public class TemperatureConvertDriver {

	public static void main(String[] args) {
		double originalValue=32;
		double convertedValue=0;
		String fromUnit = "celsius";
		String toUnit = "fahrenheit";
	
		TemperatureConverter converter = new TemperatureConverter();
		convertedValue = converter.convert(originalValue, fromUnit, toUnit);
		
		System.out.println("original : "+ originalValue);
		System.out.println(fromUnit + "-->" + toUnit);
		System.out.println("converted : "+ convertedValue);
	}

}
