package sqa.test;

// A driver to testing getConversionFactor under MassConverter Class

import sqa.main.MassConverter;

public class MassGetConversionFactorDriver {

	public static void main(String[] args) {		
		String from = "gram";
		String to = "oz";
		double conversionValue = 0;
		
		MassConverter converter = new MassConverter();
		conversionValue = converter.getConversionFactor(from, to);
		System.out.println(from + " to " + to + " --> " + conversionValue); //expected 0.035
	}

}
