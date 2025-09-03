import java.util.Scanner;

public class CurrencyBreakdown {
    public static Scanner scanner = new Scanner(System.in);

    public static double getDoubleInput(String prompt){
        System.out.print(prompt);
        return scanner.nextDouble();
    }

    public static void main(String[] args){
        final int CENTS_IN_DOLLAR = 100;
        final int CENTS_IN_QUARTERS = 25;
        final int CENTS_IN_DIMES = 10; 
        final int CENTS_IN_NICKLES = 5;  
        final int CENTS_IN_PENNIES = 1;       
       
        double amount = getDoubleInput("Enter a monetary amount: $");
        int cents = (int)(amount * 100);
        
        int dollars = cents / CENTS_IN_DOLLAR;
        cents = cents % CENTS_IN_DOLLAR;
        int quarters = cents / CENTS_IN_QUARTERS;
        cents = cents % CENTS_IN_QUARTERS;
        int dimes = cents / CENTS_IN_DIMES;
        cents = cents % CENTS_IN_DIMES;
        int nickles = cents / CENTS_IN_NICKLES;
        cents = cents % CENTS_IN_NICKLES;
        int pennies = cents / CENTS_IN_PENNIES;
        cents = cents % CENTS_IN_PENNIES;

        System.out.println("Dollars: " + dollars);
        System.out.println("Quarters: " + quarters);
        System.out.println("Dimes: " + dimes);
        System.out.println("Nickles: " + nickles);
        System.out.println("Pennies: " + pennies);

    }

}