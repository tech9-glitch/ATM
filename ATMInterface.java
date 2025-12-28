import java.util.Scanner;

public class ATMInterface {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        User user = new User("arman123", 1234);

        System.out.print("Enter User ID: ");
        String uid = sc.next();

        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();

        if (uid.equals(user.userId) && pin == user.pin) {
            System.out.println("Login Successful");
            ATM atm = new ATM();
            atm.menu();
        } else {
            System.out.println("Invalid Credentials");
        }
    }
}
