package observation;

import java.util.Scanner;

public class obs1 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the value of N: ");
        int number = input.nextInt();

        if (number < 0) {
            System.out.println("N should not be a negative number.");
        } else {
            int result = number * (number + 1) / 2;

            System.out.println("The sum of numbers from 1 to " + number + " is: " + result);
        }

        input.close();
        System.out.println("================");  
        System.out.println("KAVINRAJA A R");         
        System.out.println("2117250020194");         
        System.out.println("================"); 
    }
}
