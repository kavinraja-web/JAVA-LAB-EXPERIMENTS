package observation;

import java.util.Scanner;

public class obs3 {

    static int calls = 0;

    public static int fibonacci(int value) {
        calls++;

        if (value == 0)
            return 0;

        if (value == 1)
            return 1;

        return fibonacci(value - 1) + fibonacci(value - 2);
    }

    public static void displaySeries(int terms) {
        for (int index = 0; index < terms; index++) {
            System.out.print(fibonacci(index) + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("1. Fibonacci Series");
        System.out.println("2. Fibonacci Value");
        System.out.println("3. Fibonacci Calls");
        System.out.print("Enter your choice: ");

        int choice = input.nextInt();

        switch (choice) {

            case 1:
                System.out.print("Enter number: ");
                int terms = input.nextInt();

                if (terms <= 0) {
                    System.out.println("Invalid input");
                } else {
                    calls = 0;
                    displaySeries(terms);
                }
                break;

            case 2:
                System.out.print("Enter a number: ");
                int n = input.nextInt();

                if (n < 0) {
                    System.out.println("Invalid input");
                } else {
                    calls = 0;
                    System.out.println("Fibonacci value: " + fibonacci(n));
                }
                break;

            case 3:
                System.out.print("Enter a number: ");
                int num = input.nextInt();

                if (num < 0) {
                    System.out.println("Invalid input");
                } else {
                    calls = 0;
                    fibonacci(num);
                    System.out.println("Total function calls: " + calls);
                }
                break;

            default:
                System.out.println("Invalid choice");
        }
        System.out.println("================");  
        System.out.println("KAVINRAJA A R");         
        System.out.println("2117250020194");         
        System.out.println("================"); 

        input.close();
    }
}