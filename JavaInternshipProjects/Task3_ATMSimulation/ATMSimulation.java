import java.util.Scanner;

public class ATMSimulation {

    static double balance = 1000;   // Initial balance

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        System.out.println("=== Welcome to ATM Machine ===");

        do {
            System.out.println("\nChoose an option:");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    checkBalance();
                    break;

                case 2:
                    deposit(sc);
                    break;

                case 3:
                    withdraw(sc);
                    break;

                case 4:
                    System.out.println("Thank you for using ATM. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please select 1-4");
            }

        } while (choice != 4);

        sc.close();
    }

    // Method to check balance
    static void checkBalance() {
        System.out.println("Your current balance is: Rs " + balance);
    }

    // Method to deposit money
    static void deposit(Scanner sc) {
       System.out.print("Enter amount to deposit: Rs ");
        double amount = sc.nextDouble();

        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful!");
        } else {
            System.out.println("Invalid amount.");
        }
    }

    // Method to withdraw money
    static void withdraw(Scanner sc) {
 System.out.print("Enter amount to withdraw: Rs ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful!");
        }
    }
}
