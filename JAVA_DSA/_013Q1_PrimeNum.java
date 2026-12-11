package Java.JAVA_DSA;

import java.util.Arrays;
import java.util.Scanner;

/**
 * ============================================================================
 * PRIME NUMBERS: SQRT(N) TRIAL DIVISION & SIEVE OF ERATOSTHENES
 * ============================================================================
 * 1. Prime Number Definition: An integer greater than 1 that has exactly two
 *    distinct positive divisors: 1 and itself (2 is the smallest and only even
 *    prime; 0, 1, and negative numbers are NOT prime).
 * 2. Why Check Only Up to sqrt(N) ('i * i <= n'):
 *    Factors of N always come in pairs (a * b = N). If N has any factor larger
 *    than sqrt(N), its paired factor MUST be smaller than sqrt(N). Checking up
 *    to sqrt(N) reduces single-number primality time from O(N) to O(sqrt(N)).
 * 3. Finding All Primes Up to N:
 *    - Repeated Trial Division (primeBetween): Calls isPrime(i) for each number
 *      from 2 to N -> O(N * sqrt(N)) time, O(1) space.
 *    - Sieve of Eratosthenes (Counterpart): Marks multiples of each prime in a
 *      boolean[] array -> O(N log log N) time, O(N) auxiliary space.
 * ============================================================================
 */
public class _013Q1_PrimeNum {
    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. CHECK IF 'N' IS PRIME & PRINT ALL PRIMES UP TO 'N'
        // --------------------------------------------------------------------
        // Take user input; till that number find all prime numbers and say if that number is prime or not.
        System.out.println("--- 1. Prime Check & Primes Up To N Output ---");
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a number N: ");
        int n = in.nextInt();

        System.out.println("Is " + n + " prime? " + isPrime(n));
        System.out.print("Primes up to " + n + " (Trial Division): ");
        primeBetween(n);
        System.out.println();

        // --------------------------------------------------------------------
        // 2. SIEVE OF ERATOSTHENES FOR FAST RANGE PRIMES (COUNTERPART EXAMPLE)
        // --------------------------------------------------------------------
        System.out.println("\n--- 2. Sieve of Eratosthenes Output ---");
        System.out.print("Primes up to " + n + " (Sieve):          ");
        sievePrimes(n);
        System.out.println();

        in.close();
    }

    // ------------------------------------------------------------------------
    // A. CHECK IF A SINGLE NUMBER IS PRIME -> O(sqrt(N)) TIME, O(1) SPACE
    // ------------------------------------------------------------------------
    // Check prime or not
    static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }

        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }

        // - or - while loop (Preserved Note):

        /*
        int c = 2;
        while (c * c <= n) {
            if (n % c == 0) {
                return false;
            }
            c++;
        }
        */

        return true;
    }

    // ------------------------------------------------------------------------
    // B. PRINT ALL PRIMES BETWEEN 2 AND N -> O(N * sqrt(N)) TIME, O(1) SPACE
    // ------------------------------------------------------------------------
    // Print primes between 2 and n
    static void primeBetween(int n) {
        for (int i = 2; i <= n; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
    }

    // ------------------------------------------------------------------------
    // C. SIEVE OF ERATOSTHENES -> O(N log log N) TIME, O(N) SPACE (COUNTERPART)
    // ------------------------------------------------------------------------
    static void sievePrimes(int n) {
        if (n < 2) {
            return;
        }

        boolean[] isPrimeArr = new boolean[n + 1];
        Arrays.fill(isPrimeArr, true);
        isPrimeArr[0] = false;
        isPrimeArr[1] = false;

        for (int p = 2; p * p <= n; p++) {
            if (isPrimeArr[p]) {
                // Mark all multiples of p starting from p * p as non-prime
                for (int multiple = p * p; multiple <= n; multiple += p) {
                    isPrimeArr[multiple] = false;
                }
            }
        }

        for (int i = 2; i <= n; i++) {
            if (isPrimeArr[i]) {
                System.out.print(i + " ");
            }
        }
    }
}

/*
 * ============================================================================
 * CAUTION / COMMON PITFALLS:
 * ============================================================================
 * 1. Integer Overflow in 'i * i <= n' for Very Large 'n':
 *    When 'n' is close to Integer.MAX_VALUE (2,147,483,647, which itself is
 *    prime!), 'i' reaches 46,341 and 'i * i' overflows signed 32-bit int into
 *    a negative number, causing an infinite loop! For huge inputs, write
 *    'i <= n / i' instead of 'i * i <= n'—it avoids overflow without Math.sqrt().
 *
 * 2. Why '<=' Must Be Used Instead of '<' in 'i * i <= n':
 *    For perfect squares like n = 4, 9, 25, or 49, the only prime factor is
 *    exact sqrt(n). Using 'i * i < n' skips checking i = 2 for n = 4 and
 *    falsely reports 4, 9, and 25 as prime!
 *
 * 3. Handling 0, 1, and Negative Numbers ('if (n <= 1) return false;'):
 *    Without the 'n <= 1' guard at the top, the loop 'i * i <= n' wouldn't run
 *    for n = 1 or negative numbers and would falsely return 'true'.
 * ============================================================================
 */