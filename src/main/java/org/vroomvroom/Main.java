package org.vroomvroom;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {
    public static void main(String[] args) {

        // pool
        ExecutorService executor = Executors.newFixedThreadPool(2);

        // input list
        List<Double> celsiusTemps = Arrays.asList(0.0, 10.0, 20.0, 30.0, 40.0, 50.0, 100.0);

        // futures list
        List<Future<Double>> futures = new ArrayList<>();

        // send all future to executor, and put them in the list
        for (Double celsius : celsiusTemps) {
            Future<Double> future = executor.submit(new CelsiusToFahrenheit(celsius));
            futures.add(future);
        }

        // now we get this shit done
        for (int i = 0; i < celsiusTemps.size(); i++) {
            try {
                // each temp
                Double celsius = celsiusTemps.get(i);
                // wait to get each conversion
                Double fahrenheit = futures.get(i).get();
                // %(total chars).(number of decimal positions) f(float)
                System.out.printf("| %5.1f | %6.2f |\n", celsius, fahrenheit);
            } catch (Exception e) {
                System.err.println("Processing error: " + e.getMessage());
            }
        }

        // close executor
        executor.shutdown();
        System.out.println("\nJob is done. Very good y tira pa casa");
    }
}