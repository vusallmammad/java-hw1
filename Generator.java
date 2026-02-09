/**
 * Project: Random Number Generator and Descriptive Statistics
 * Class: Generator
 * Author: Vusal Mammadov
 * Date: 09.02.2026
 * 
 * The program generates random numbers using three different built-in Java random number generators:
 * java.util.Random, Math.random(), and java.util.concurrent.ThreadLocalRandom. It calculates basic 
 * descriptive statistics including mean, standard deviation, minimum, and maximum for each generator 
 * and displays the results in a tabular format.
 */

import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

// Class definition
public class Generator {

    // Class attribute (accessibility: private)
    private final int[] sampleSizes = {10, 100, 1000};

    /**
     * Populates an ArrayList with n random double values using a specified random number generator.
     * 
     * @param n The number of random numbers to generate.
     * @param randNumGen The random number generator identifier (1 for Random, 2 for Math.random(), 3 for ThreadLocalRandom).
     * @return An ArrayList of n random numbers in the range [0, 1).
     */

    // Method definition (accessibility: public)
    public ArrayList<Double> populate(int n, int randNumGen) {
        // Object instantiation
        ArrayList<Double> randomValues = new ArrayList<>();
        Random random = new Random(); // Object instantiation (used when randNumGen == 1)
        
        // Generate random numbers based on the chosen generator
        for (int i = 0; i < n; i++) {
            double value = 0;
            switch (randNumGen) {
                case 1:
                    value = random.nextDouble();
                    break;
                case 2:
                    value = Math.random();
                    break;
                case 3:
                    value = ThreadLocalRandom.current().nextDouble();
                    break;
                default:
                    throw new IllegalArgumentException("Invalid generator type");
            }
            randomValues.add(value);
        }
        return randomValues;
    }

    /**
     * Calculates and returns descriptive statistics for a list of random values.
     * 
     * @param randomValues The ArrayList of random numbers to analyze.
     * @return An ArrayList containing [n, mean, stddev, min, max].
     */

    public ArrayList<Double> statistics(ArrayList<Double> randomValues) {
        int n = randomValues.size();
        double sum = 0, sumOfSquares = 0;
        double min = Double.MAX_VALUE, max = -Double.MAX_VALUE;

        for (double value : randomValues) {
            sum += value;
            sumOfSquares += value * value;
            if (value < min) min = value;
            if (value > max) max = value;
        }

        // Calculate the mean
        double mean = sum / n;

        // Calculate sample standard deviation using Bessel's correction (n - 1)
        double variance = (sumOfSquares - n * mean * mean) / (n - 1);
        double stddev = Math.sqrt(variance);

        ArrayList<Double> results = new ArrayList<>();
        results.add((double) n);
        results.add(mean);
        results.add(stddev);
        results.add(min);
        results.add(max);

        return results;
    }

    /**
     * Displays the statistical results in a tabular format.
     * 
     * @param results The ArrayList of results to display.
     * @param headerOn Whether to display the header row.
     */

    public void display(ArrayList<Double> results, boolean headerOn) {
        if (headerOn) {
            System.out.println("n\tMean\tStddev\tMin\tMax");
        }
        System.out.printf("%d\t%.4f\t%.4f\t%.4f\t%.4f\n", 
                          results.get(0).intValue(), 
                          results.get(1), 
                          results.get(2), 
                          results.get(3), 
                          results.get(4));
    }

    /**
     * Executes the population, statistics, and display methods for all combinations of n values and random number generators.
     */

    public void execute() {
        String[] generatorNames = {"java.util.Random", "Math.random()", "ThreadLocalRandom"};

        // Test for each random number generator
        for (int gen = 1; gen <= 3; gen++) {
            System.out.println("Generator: " + generatorNames[gen - 1]);
            boolean headerPrinted = false;

            // Test for each sample size using the class attribute sampleSizes
            for (int n : sampleSizes) {
                ArrayList<Double> randomValues = populate(n, gen);
                ArrayList<Double> stats = statistics(randomValues);
                display(stats, !headerPrinted);
                headerPrinted = true;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Generator g = new Generator(); // Object instantiation
        g.execute();
    }
}
