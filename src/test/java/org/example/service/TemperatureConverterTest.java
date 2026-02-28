package org.example.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TemperatureConverterTest {

    @Test
    void testConversion() {

        TemperatureConverter converter = new TemperatureConverter();

        assertEquals(32, converter.celsiusToFahrenheit(0));
        assertEquals(0, converter.fahrenheitToCelsius(32));
    }
}