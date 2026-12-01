package observation;

import java.util.Scanner;
import java.text.DecimalFormat;

interface BankOperations {
    void addMoney(double value);
    void takeMoney(double value);
    void showBalance();
}

class BankAccount implements BankOperations {

    private double currentBalance;
    private final DecimalFormat formatter = new DecimalFormat("0.00");

    BankAccount(double openingBalance) {
        currentBalance = openingBalance;
    }

    public void addMoney(double value) {
        if (value <= 0) {
            System.out.println("Invalid deposit amount");
        } else {
            currentBalance += value;
            System.out.println("Balance = " + formatter.format(currentBalance));
        }
    }

    public void takeMoney(double value) {
        if (value <= 0) {
            System.out.println("Invalid withdrawal amount");
        } else if (value > currentBalance) {
            System.out.println("Insufficient balance");
        } else {
            currentBalance -= value;
            System.out.println("Withdrawal successful");
            System.out.println("Balance = " + formatter.format(currentBalance));
        }
    }

    public void showBalance() {
        System.out.println("Balance = " + formatter.format(currentBalance));
    }
}

public class obs6 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Initial Balance: ");
        double openingBalance = input.nextDouble();

        BankOperations userAccount = new BankAccount(openingBalance);
        int menuOption;

        
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Display Balance");
       
           
            
            do {
           System.out.print("Menu choice: ");
	         menuOption = input.nextInt();
            switch (menuOption) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    userAccount.addMoney(input.nextDouble());
                    break;

                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    userAccount.takeMoney(input.nextDouble());
                    break;

                case 3:
                    userAccount.showBalance();
                    break;

                case 4:
                	break;

                default:
                    System.out.println("Invalid choice");
            }

    }while(menuOption!=4);
        System.out.println("================");  
        System.out.println("KAVINRAJA A R");         
        System.out.println("2117250020194");         
        System.out.println("================"); 

        input.close();
    }
}