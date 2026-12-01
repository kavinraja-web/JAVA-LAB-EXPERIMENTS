package observation;

import java.util.Scanner;

public class obs2 {

    static boolean isPrime(int n) {
        if (n <= 1)
            return false;

        if (n == 2)
            return true;

        if (n % 2 == 0)
            return false;

        int limit = (int) Math.sqrt(n);

        for (int divisor = 3; divisor <= limit; divisor += 2) {
            if (n % divisor == 0)
                return false;
        }

        return true;
    }

    static boolean isValidInteger(String s) {
        if (s.isEmpty())
            return false;

        int start = 0;

        if (s.charAt(0) == '+' || s.charAt(0) == '-') {
            start = 1;

            if (s.length() == 1)
                return false;
        }

        for (int i = start; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i)))
                return false;
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a Number:");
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
                        if (result.length() > 0)
                            result.append(" ");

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
        System.out.println("Name: KAVINRAJA A R");
        System.out.println("Reg. no: 2117250020194");
        System.out.println("----------------------------");
    }
}