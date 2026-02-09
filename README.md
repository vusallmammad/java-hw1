# Random Number Generator and Descriptive Statistics

A Java program that generates random numbers using different built-in Java random number generators and analyzes the generated data using descriptive statistics.

## Description

The program generates `n` random double values in the range `[0, 1)` using three different approaches and computes descriptive statistics for each:

- **java.util.Random**
- **Math.random()**
- **java.util.concurrent.ThreadLocalRandom**

For each generator, the program calculates:
- Number of elements (`n`)
- Mean
- Sample standard deviation (using Bessel's correction)
- Minimum
- Maximum

Results are displayed in a tabular format for sample sizes of 10, 100, and 1000.

## Author

Vusal Mammadov
