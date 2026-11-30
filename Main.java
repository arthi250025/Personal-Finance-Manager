import dao.TransactionDAO;
import model.Transaction;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        Transaction transaction = new Transaction(
            "Expense",
            "Food",
            new BigDecimal("150.00"),
            "Lunch",
            LocalDate.now()
        );

        TransactionDAO dao = new TransactionDAO();

        boolean result = dao.addTransaction(transaction);

        if (result) {
            System.out.println("Transaction added successfully!");
        } else {
            System.out.println("Failed to add transaction.");
        }
    }
}