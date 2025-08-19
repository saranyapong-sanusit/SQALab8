package sqa.test.temperature;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import sqa.main.TemperatureConverter;

class TemperatureConvertTest {

	@Test
	public void testCelsiusToFahrenheit() {
		TemperatureConverter converter = new TemperatureConverter();
		double expected = 33.8;
		assertEquals(expected,converter.convert(1, "celsius", "fahrenheit"));
	}

}
