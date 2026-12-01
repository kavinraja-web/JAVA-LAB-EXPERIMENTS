package observation;

import java.util.InputMismatchException;
import java.util.Scanner;

public class obs7 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Enter numerator: ");
            int dividend = input.nextInt();

            System.out.print("Enter denominator: ");
            int divisor = input.nextInt();

            if (divisor == 0) {
                System.out.println("Error: Division by zero is not allowed.");
            } else {
                System.out.println("Quotient = " + (dividend / divisor));
            }

        } catch (InputMismatchException e) {

            System.out.println("Invalid Input");

        } finally {

            System.out.println("Program execution completed");
            input.close();
        }
        System.out.println("================");  
        System.out.println("KAVINRAJA A R");         
        System.out.println("2117250020194");         
        System.out.println("================"); 
    }
}