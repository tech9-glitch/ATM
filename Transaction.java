import java.util.ArrayList;

public class Transaction {
    ArrayList<String> history = new ArrayList<>();

    void addTransaction(String detail) {
        history.add(detail);
    }

    void showHistory() {
        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (String h : history) {
                System.out.println(h);
            }
        }
    }
}
