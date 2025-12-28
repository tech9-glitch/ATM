import java.util.Scanner;

public class ATM {
    Account account = new Account();
    Transaction transaction = new Transaction();
    Scanner sc = new Scanner(System.in);

    void menu() {
        int choice;
        do {
            System.out.println("\n--- ATM MENU ---");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    transaction.showHistory();
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double w = sc.nextDouble();
                    if (w <= account.balance) {
                        account.withdraw(w);
                        transaction.addTransaction("Withdrawn: " + w);
                        System.out.println("Withdraw successful");
                    } else {
                        System.out.println("Insufficient balance");
                    }
                    break;

                case 3:
                    System.out.print("Enter amount to deposit: ");
                    double d = sc.nextDouble();
                    account.deposit(d);
                    transaction.addTransaction("Deposited: " + d);
                    System.out.println("Deposit successful");
                    break;

                case 4:
                    System.out.print("Enter amount to transfer: ");
                    double t = sc.nextDouble();
                    if (t <= account.balance) {
                        account.withdraw(t);
                        transaction.addTransaction("Transferred: " + t);
                        System.out.println("Transfer successful");
                    } else {
                        System.out.println("Insufficient balance");
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using ATM");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 5);
    }
}
