import java.util.Scanner;

public class EliteSACCOInterestReport {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

       
        System.out.print("Enter number of SACCO members to process: ");
        int members = getValidInt(input);

        //  For loop to process each member
        for (int i = 1; i <= members; i++) {
            System.out.println("\n--- Member " + i + " ---");

            System.out.print("Enter principal amount (UGX): ");
            double principal = getValidDouble(input);
          
            System.out.print("Enter investment period (in years): ");
            int years = getValidInt(input);

            System.out.print("Enter annual interest rate (%): ");
            double rate = getValidDouble(input);

           
            if (rate <= 0) {
                System.out.println("⚠️ Invalid interest rate. Must be greater than 0.");
                continue;
            }

            // Calculate interest
            double interest = (principal * rate * years) / 100;

           
            if (interest >= 100000) {
                System.out.println("✅ Member qualifies for bonus interest.");
            } else {
                System.out.println("ℹ️ Member does not qualify for bonus interest.");
            }

            // Display summary
            System.out.printf("Principal: UGX %.2f%n", principal);
            System.out.println("Period: " + years + " years");
            System.out.printf("Interest Accrued: UGX %.2f%n", interest);
        }

        input.close();
    }

    // Helper methods for input validation
    public static int getValidInt(Scanner input) {
        while (true) {
            try {
                int val = Integer.parseInt(input.nextLine().trim());
                if (val >= 0) return val;
                else System.out.print("Enter a non-negative integer: ");
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter a valid integer: ");
            }
        }
    }

    public static double getValidDouble(Scanner input) {
        while (true) {
            try {
                double val = Double.parseDouble(input.nextLine().trim());
                if (val >= 0) return val;
                else System.out.print("Enter a non-negative number: ");
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter a valid number: ");
            }
        }
    }
}
