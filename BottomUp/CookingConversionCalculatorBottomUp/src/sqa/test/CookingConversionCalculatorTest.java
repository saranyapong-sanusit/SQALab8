package sqa.test;

import sqa.main.CookingConversionCalculator;

public class CookingConversionCalculatorTest {

	public static void main(String[] args) {
		  CookingConversionCalculator calculator = new CookingConversionCalculator();

	      double massResult = calculator.convert(1, "mass", "cup", "gram"); //expected 125
	      System.out.println(massResult);
	        
	      double liquidResult = calculator.convert(1, "liquid", "cup", "ml"); //expected 250
	      System.out.println(liquidResult);
	        
	      double tempResult = calculator.convert(0, "temperature", "celsius", "fahrenheit"); //expected 32
	      System.out.println(tempResult);
	        
	}

}
