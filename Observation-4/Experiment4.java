package observation;

import java.util.Scanner;

public class obs4 {

    String carModel;
    String carColor;

    void begin() {
        System.out.println(carModel + " (" + carColor + ") has started.");
    }

    void halt() {
        System.out.println(carModel + " (" + carColor + ") has stopped.");
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Test Case Number: ");

        int testNumber = input.nextInt();
        input.nextLine();

        obs4 vehicle = new obs4();

        if (testNumber == 1) {

            System.out.print("Enter model: ");
            vehicle.carModel = input.nextLine();

            System.out.print("Enter color: ");
            vehicle.carColor = input.nextLine();

            vehicle.begin();
            vehicle.halt();

        } else if (testNumber == 2) {

            vehicle.begin();

        } else if (testNumber == 3) {

            System.out.print("Enter model: ");
            vehicle.carModel = input.nextLine();

            System.out.print("Enter color: ");
            vehicle.carColor = input.nextLine();

            vehicle.begin();

        } else if (testNumber == 4) {

            obs4 firstVehicle = new obs4();
            obs4 secondVehicle = new obs4();

            System.out.print("Enter model for car 1: ");
            firstVehicle.carModel = input.nextLine();

            System.out.print("Enter color for car 1: ");
            firstVehicle.carColor = input.nextLine();

            System.out.print("Enter model for car 2: ");
            secondVehicle.carModel = input.nextLine();

            System.out.print("Enter color for car 2: ");
            secondVehicle.carColor = input.nextLine();

            firstVehicle.begin();
            secondVehicle.begin();

        } else if (testNumber == 5) {

            System.out.print("Enter model: ");
            vehicle.carModel = input.nextLine();

            System.out.print("Enter color: ");
            vehicle.carColor = input.nextLine();

            vehicle.begin();

        } else if (testNumber == 6) {

            System.out.print("Enter model: ");
            vehicle.carModel = input.nextLine();

            System.out.print("Enter color: ");
            vehicle.carColor = input.nextLine();

            vehicle.halt();

        } else if (testNumber == 7) {

            System.out.print("Enter model: ");
            vehicle.carModel = input.nextLine();

            System.out.print("Enter first color: ");
            vehicle.carColor = input.nextLine();

            vehicle.begin();

            System.out.print("Enter new color: ");
            vehicle.carColor = input.nextLine();

            vehicle.begin();

        } else if (testNumber == 8) {

            System.out.print("Enter model: ");
            vehicle.carModel = input.nextLine();

            System.out.print("Enter color: ");
            vehicle.carColor = input.nextLine();

            vehicle.begin();

        } else if (testNumber == 9) {

            System.out.print("Enter model: ");
            vehicle.carModel = input.nextLine();

            System.out.print("Enter color: ");
            vehicle.carColor = input.nextLine();

            vehicle.begin();
            vehicle.begin();

        } else if (testNumber == 10) {

            System.out.print("Enter model: ");
            vehicle.carModel = input.nextLine();

            System.out.print("Enter color: ");
            vehicle.carColor = input.nextLine();

            vehicle.begin();
            vehicle.halt();
            vehicle.begin();

        } else {

            System.out.println("Invalid Test Case");
        }
        System.out.println("================");  
        System.out.println("KAVINRAJA A R");         
        System.out.println("2117250020194");         
        System.out.println("================");

        input.close();
    }
}