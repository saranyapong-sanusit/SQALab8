package sqa.test;

import sqa.main.LiquidVolumeConverter;

// A driver for testing convert function in liquidVolumeConverter

public class LiquidConvertDriver {

	public static void main(String[] args) {
		double originalValue=10;
		double convertedValue=0;
		String fromUnit = "pint";
		String toUnit = "ml";
		
		LiquidVolumeConverter converter = new LiquidVolumeConverter();
		convertedValue = converter.convert(originalValue, fromUnit, toUnit);
		System.out.print("convert "+ originalValue + " " + fromUnit + " to " + convertedValue + " "+ toUnit);

	}

}
