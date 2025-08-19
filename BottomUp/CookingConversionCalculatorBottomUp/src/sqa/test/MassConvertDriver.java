package sqa.test;

// A driver to test convert function in MassConverter
import sqa.main.MassConverter;

public class MassConvertDriver {

	public static void main(String[] args) {
		double originalValue = 7;
		double convertedValue = 0;
		String from = "gram";
		String to = "oz";
		
		MassConverter converter = new MassConverter();
		convertedValue = converter.convert(originalValue, from, to);
		System.out.print("Mass converter from " + originalValue + " " + from + " to " + convertedValue + " " + to);
	}

}
