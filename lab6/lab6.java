import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

/*
 * lab6.java
 * fall 2025
 *
 * Thiago Fernandes
 *
 * convert String to double using Java Collection Stack and Queue
 */

public class lab6 {
    public static void main(String[] args) {

        // test cases - add x3 additional cases here
        test("6", 6.0);
        test("7,000,000", 7000000.0);
        test(" $$$7 000 000 ", 7000000.0);
        test("$5,678.13 ", 5678.13);
        test("$0.25", 0.25);
        test(" -$.25", -0.25);
        test("-8.96", -8.96);

        // *** three additional test cases ***
        test("123,456.789", 123456.789); // Large number with commas and decimals
        test(" - $ 1 00 ", -100.0);      // Negative with spaces and dollar sign
        test(".1", 0.1);                 // Number starting with a decimal point

    }// main

    /**
     * Converts a numeric string to a double using a Stack for the integer part
     * and a Queue for the fractional part. Allows for '$', '-', ',', '.', and spaces.
     *
     * @param a The string representation of the number.
     * @return The double value.
     */
    private static double toDouble(String a) {

        double answer = 0.0;

        Stack<Integer> s = new Stack<Integer>();
        Queue<Integer> q = new LinkedList<Integer>();

        boolean decimalFound = false;
        boolean negative = false;

        // Step 1 – place digits in stack and queue, make note of negative if applicable
        for (int i = 0; i < a.length(); i++) {
            char c = a.charAt(i);

            if (Character.isDigit(c)) {
                int digit = Character.getNumericValue(c);
                if (decimalFound) {
                    q.offer(digit); // enqueue fractional digits
                } else {
                    s.push(digit); // push integer digits
                }
            } else if (c == '.') {
                decimalFound = true;
            } else if (c == '-') {
                negative = true;
            }
            // ignore '$', ',', and spaces
        }

        // Step 2 – pop all values from stack and update value
        double powerOf10 = 1.0;
        while (!s.isEmpty()) {
            answer += s.pop() * powerOf10;
            powerOf10 *= 10.0;
        }

        // Step 3 – poll all values from queue and update value
        powerOf10 = 0.1;
        while (!q.isEmpty()) {
            answer += q.poll() * powerOf10;
            powerOf10 /= 10.0;
        }

        // Step 4 – set value as negative if applicable
        if (negative) {
            answer *= -1.0;
        }

        return answer;

    }// toDouble

    // test method
    private static void test(String s, double expected) {

        double actual = toDouble(s);

        if (actual == expected)
            System.out.printf("Passed: %15s => %15f\n", s, actual);
        else
            System.out.printf(" Error: %15s => %15f   Expected: %15f\n", s, actual, expected);

    } // test

}// class
