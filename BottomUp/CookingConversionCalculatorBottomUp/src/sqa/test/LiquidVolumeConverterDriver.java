package sqa.test;

import sqa.main.CookingConversionCalculator;

// A driver for testing Liquid VolumeConverterDriver Class

public class LiquidVolumeConverterDriver {

	public static void main(String[] args) {
		double originalValue = 9;
		double convertedValue = 0;
		String choice="liquid";
		String fromUnit="quart";
		String toUnit="liter";
		
		CookingConversionCalculator converter = new CookingConversionCalculator();
		convertedValue = converter.convert(originalValue, choice, fromUnit, toUnit);
		System.out.print("convert " + originalValue + " " + fromUnit + " --> " + convertedValue + " " + toUnit);
	}

}
