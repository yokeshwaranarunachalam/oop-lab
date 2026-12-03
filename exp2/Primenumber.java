package lab;

import java.util.Scanner;

public class Primenumber {

    // Check whether a number is prime
    static boolean isPrime(int n) {
        if (n <= 1) return false;        // 0, 1, negatives are never prime
        if (n == 2) return true;         // smallest and only even prime
        if (n % 2 == 0) return false;    // other even numbers are not prime
        
        int limit = (int) Math.sqrt(n);
        for (int divisor = 3; divisor <= limit; divisor += 2) {
            if (n % divisor == 0) return false;
        }
        return true;
    }

    // Check if a string is a valid integer (handles +/- sign)
    static boolean isValidInteger(String s) {
        if (s.isEmpty()) return false;
        int start = 0;
        if (s.charAt(0) == '+' || s.charAt(0) == '-') {
            start = 1;
            if (s.length() == 1) return false;
        }
        for (int i = start; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        String line = scanner.nextLine().trim();

        String[] parts = line.split("\\s+");

        if (parts.length == 1) {
            if (isValidInteger(parts[0])) {
                int n = Integer.parseInt(parts[0]);
                if (isPrime(n)) {
                    System.out.println(n + " is Prime");
                } else {
                    System.out.println(n + " is Not Prime");
                }
            } else {
                System.out.println("Invalid input! Please enter a valid integer.");
            }

        } else if (parts.length == 2) {
            if (isValidInteger(parts[0]) && isValidInteger(parts[1])) {
                int start = Integer.parseInt(parts[0]);
                int end = Integer.parseInt(parts[1]);
                if (start > end) {
                    int temp = start;
                    start = end;
                    end = temp;
                }

                StringBuilder result = new StringBuilder();
                for (int i = start; i <= end; i++) {
                    if (isPrime(i)) {
                        if (result.length() > 0) result.append(" ");
                        result.append(i);
                    }
                }

                if (result.length() > 0) {
                    System.out.println("Prime numbers between " + start + " and " + end + ": " + result);
                } else {
                    System.out.println("No prime numbers between " + start + " and " + end);
                }
            } else {
                System.out.println("Invalid input! Please enter valid integers.");
            }

        } else {
            System.out.println("Invalid input! Please enter either one number or two numbers separated by a space.");
        }

        scanner.close();
        System.out.println("----------------------------");
		System.out.println("Name: YOKESHWARAN A");
		System.out.println("Reg. no: 2117250020528");
		System.out.println("----------------------------");
    }
}