package dao;

import database.DBConnection;
import model.Transaction;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TransactionDAO {

    public boolean addTransaction(Transaction transaction) {

        String sql = "INSERT INTO transactions "
                + "(type, category, amount, description, transaction_date) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, transaction.getType());
            statement.setString(2, transaction.getCategory());
            statement.setBigDecimal(3, transaction.getAmount());
            statement.setString(4, transaction.getDescription());
            statement.setDate(5,
                    java.sql.Date.valueOf(transaction.getTransactionDate()));

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public java.util.List<Transaction> getAllTransactions() {

        java.util.List<Transaction> transactions =
                new java.util.ArrayList<>();

        String sql = "SELECT * FROM transactions ORDER BY id DESC";

        try (java.sql.Connection connection =
                     database.DBConnection.getConnection();

             java.sql.PreparedStatement statement =
                     connection.prepareStatement(sql);

             java.sql.ResultSet result = statement.executeQuery()) {

            while (result.next()) {

                Transaction transaction = new Transaction(
                    result.getString("type"),
                    result.getString("category"),
                    result.getBigDecimal("amount"),
                    result.getString("description"),
                    result.getDate("transaction_date").toLocalDate()
                );

                transaction.setId(result.getInt("id"));

                transactions.add(transaction);
            }

        } catch (java.sql.SQLException e) {
            e.printStackTrace();
        }

        return transactions;
    }

public java.math.BigDecimal getTotalIncome() {

    String sql = "SELECT COALESCE(SUM(amount), 0) "
               + "FROM transactions WHERE type = ?";

    try (java.sql.Connection connection =
                 database.DBConnection.getConnection();

         java.sql.PreparedStatement statement =
                 connection.prepareStatement(sql)) {

        statement.setString(1, "Income");

        try (java.sql.ResultSet result = statement.executeQuery()) {

            if (result.next()) {
                return result.getBigDecimal(1);
            }
        }

    } catch (java.sql.SQLException e) {
        e.printStackTrace();
    }

    return java.math.BigDecimal.ZERO;
}

public java.math.BigDecimal getTotalExpenses() {

    String sql = "SELECT COALESCE(SUM(amount), 0) "
               + "FROM transactions WHERE type = ?";

    try (java.sql.Connection connection =
                 database.DBConnection.getConnection();

         java.sql.PreparedStatement statement =
                 connection.prepareStatement(sql)) {

        statement.setString(1, "Expense");

        try (java.sql.ResultSet result = statement.executeQuery()) {

            if (result.next()) {
                return result.getBigDecimal(1);
            }
        }

    } catch (java.sql.SQLException e) {
        e.printStackTrace();
    }

    return java.math.BigDecimal.ZERO;
}

public java.math.BigDecimal getCurrentBalance() {

    return getTotalIncome().subtract(getTotalExpenses());

}
public boolean updateTransaction(Transaction transaction) {

    String sql = "UPDATE transactions SET type = ?, category = ?, "
               + "amount = ?, description = ?, transaction_date = ? "
               + "WHERE id = ?";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, transaction.getType());
        statement.setString(2, transaction.getCategory());
        statement.setBigDecimal(3, transaction.getAmount());
        statement.setString(4, transaction.getDescription());
        statement.setDate(5,
                java.sql.Date.valueOf(transaction.getTransactionDate()));
        statement.setInt(6, transaction.getId());

        return statement.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
public boolean deleteTransaction(int id) {

    String sql = "DELETE FROM transactions WHERE id = ?";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setInt(1, id);

        return statement.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}


}