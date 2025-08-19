package sqa.test;

import sqa.main.CookingConversionCalculator;

public class TemperatureConverterDriver {

	public static void main(String[] args) {
		double originalValue=10;
		double convertedValue=0;
		String choice = "temperature";
		String fromUnit = "celsius";
		String toUnit = "farenheit";
		
		CookingConversionCalculator converter = new CookingConversionCalculator();
		convertedValue = converter.convert(originalValue, choice, fromUnit, toUnit);
		System.out.println("Test Temperature Class");
		System.out.println("originalvalue : " +originalValue);
		System.out.println("converted value : " + convertedValue);
	}
}
