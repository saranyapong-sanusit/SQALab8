package sqa.test;

import sqa.main.CookingConversionCalculator;

//A driver to test MassConverter Class

public class MassConverterDriver {

	public static void main(String[] args) {
		double originalValue = 4;
		double convertedValue = 0;
		String choice = "mass";
		String from ="teaspoon";
		String to = "gram";
		
		CookingConversionCalculator converter = new CookingConversionCalculator();
		convertedValue = converter.convert(originalValue, choice, from, to);
		System.out.println("Mass Converter Class");
		System.out.println(originalValue + " " + from);
		System.out.println(convertedValue + " " + to);
		
	}

}
