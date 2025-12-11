package org.vroomvroom;

import java.util.concurrent.Callable;

public class CelsiusToFahrenheit implements Callable<Double> {

    private double celsius;

    public CelsiusToFahrenheit(double celsius) {
        this.celsius = celsius;
    }

    @Override
    public Double call() throws Exception {
        Double result = celsius * (9.0/5.0) +32;    // .0 to make it Double
        Thread.sleep(500);
        return result;
    }
}
