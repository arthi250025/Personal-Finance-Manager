package model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Transaction {

    private int id;
    private String type;
    private String category;
    private BigDecimal amount;
    private String description;
    private LocalDate transactionDate;

    public Transaction(String type, String category,
                       BigDecimal amount, String description,
                       LocalDate transactionDate) {

        this.type = type;
        this.category = category;
        this.amount = amount;
        this.description = description;
        this.transactionDate = transactionDate;
    }

    public int getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public String getCategory() {
        return category;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getTransactionDate() {
        return transactionDate;
    }

    public void setId(int id) {
        this.id = id;
    }
}