package sqa.test;

// A driver for testing getConversionFactor function in the LiquidVolumeConverter class

import sqa.main.LiquidVolumeConverter;

public class LiquidGetConversionFactorDriver {
    public static void main(String[] args) {
        LiquidVolumeConverter liquid = new LiquidVolumeConverter();

        System.out.println("cup -> ml : " + liquid.getConversionFactor("cup", "ml"));     // expected 250
//        System.out.println("tablespoon -> ml : " + liquid.getConversionFactor("tablespoon", "ml")); // expected 15
//        System.out.println("liter -> gallon : " + liquid.getConversionFactor("liter", "gallon"));   // expected 0.264
    }
}
