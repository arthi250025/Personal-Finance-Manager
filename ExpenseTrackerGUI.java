package gui;

import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.RowFilter;

import dao.TransactionDAO;
import model.Transaction;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;
import java.util.LinkedHashMap;

public class ExpenseTrackerGUI extends JFrame {

    private static final Color APP_BG = new Color(245, 247, 251);
    private static final Color SIDEBAR_BG = new Color(24, 39, 75);
    private static final Color PRIMARY = new Color(37, 99, 235);
    private static final Color INCOME_COLOR = new Color(22, 163, 74);
    private static final Color EXPENSE_COLOR = new Color(239, 100, 97);
    private static final Color CARD_BG = Color.WHITE;
    private static final Color TEXT_DARK = new Color(30, 41, 59);
    private static final Color TEXT_MUTED = new Color(100, 116, 139);

    private JTextField categoryField;
    private JTextField amountField;
    private JTextField descriptionField;

    private JComboBox<String> typeBox;

    private JTable transactionTable;
    private DefaultTableModel tableModel;

    private JLabel incomeLabel;
    private JLabel expenseLabel;
    private JLabel balanceLabel;

    public ExpenseTrackerGUI() {

    	setTitle("Personal Finance Manager");
    	setSize(1200, 750);
    	setMinimumSize(new Dimension(1000, 650));
    	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    	setLocationRelativeTo(null);
    	getContentPane().setBackground(APP_BG);
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(APP_BG);

        JLabel title = new JLabel(
                "PERSONAL FINANCE MANAGER", JLabel.CENTER);

        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(TEXT_DARK);
        title.setBorder(
                BorderFactory.createEmptyBorder(20, 10, 15, 10));

        headerPanel.add(title, BorderLayout.NORTH);

        // Dashboard
        JPanel dashboardPanel = new JPanel(
                new GridLayout(1, 3, 15, 10));

        incomeLabel = new JLabel("INCOME     ₹0", JLabel.CENTER);
        expenseLabel = new JLabel("EXPENSES     ₹0", JLabel.CENTER);
        balanceLabel = new JLabel("BALANCE     ₹0", JLabel.CENTER);
        incomeLabel.setFont(new Font("Arial", Font.BOLD, 19));
        expenseLabel.setFont(new Font("Arial", Font.BOLD, 19));
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 19));
        dashboardPanel.setBackground(APP_BG);
        dashboardPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 25, 15, 25));

        incomeLabel.setOpaque(true);
        incomeLabel.setBackground(CARD_BG);
        incomeLabel.setForeground(INCOME_COLOR);
        incomeLabel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(
                                0, 5, 0, 0, INCOME_COLOR),
                        BorderFactory.createEmptyBorder(
                                25, 15, 25, 15)));
        expenseLabel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(
                                0, 5, 0, 0, EXPENSE_COLOR),
                        BorderFactory.createEmptyBorder(
                                25, 15, 25, 15)));
        balanceLabel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(
                                0, 5, 0, 0, PRIMARY),
                        BorderFactory.createEmptyBorder(
                                25, 15, 25, 15)));

        dashboardPanel.add(incomeLabel);
        dashboardPanel.add(expenseLabel);
        dashboardPanel.add(balanceLabel);

        headerPanel.add(dashboardPanel, BorderLayout.SOUTH);
        add(headerPanel, BorderLayout.NORTH);

        // Sidebar
        JPanel sidebarPanel = new JPanel();

        sidebarPanel.setLayout(
                new BoxLayout(sidebarPanel, BoxLayout.Y_AXIS));

        sidebarPanel.setBackground(SIDEBAR_BG);
        sidebarPanel.setPreferredSize(new Dimension(190, 0));

        sidebarPanel.setBorder(
                BorderFactory.createEmptyBorder(25, 15, 25, 15));

        JLabel appName = new JLabel(
                "<html>PERSONAL<br>FINANCE MANAGER</html>");

        appName.setFont(new Font("Arial", Font.BOLD, 19));
        appName.setForeground(Color.WHITE);
        appName.setAlignmentX(Component.LEFT_ALIGNMENT);
        appName.setBorder(
                BorderFactory.createEmptyBorder(5, 5, 10, 5));
        sidebarPanel.add(appName);
        sidebarPanel.add(Box.createVerticalStrut(40));

        JLabel menuHeading = new JLabel("MAIN MENU");
        menuHeading.setFont(new Font("Arial", Font.BOLD, 11));
        menuHeading.setForeground(new Color(180, 190, 210));
        menuHeading.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebarPanel.add(menuHeading);
        sidebarPanel.add(Box.createVerticalStrut(15));

        JLabel dashboardItem = new JLabel("   Dashboard");
        dashboardItem.setFont(new Font("Arial", Font.BOLD, 15));
        dashboardItem.setForeground(Color.WHITE);
        dashboardItem.setOpaque(true);
        dashboardItem.setBackground(PRIMARY);
        dashboardItem.setBorder(
                BorderFactory.createEmptyBorder(12, 5, 12, 5));
        dashboardItem.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 45));
        dashboardItem.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebarPanel.add(dashboardItem);
        JLabel transactionsItem = new JLabel("   ▤  Transactions");

        transactionsItem.setFont(
                new Font("Arial", Font.BOLD, 15));

        transactionsItem.setForeground(Color.WHITE);
        transactionsItem.setOpaque(true);
        transactionsItem.setBackground(SIDEBAR_BG);

        transactionsItem.setBorder(
                BorderFactory.createEmptyBorder(
                        12, 5, 12, 5));

        transactionsItem.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 45));

        transactionsItem.setAlignmentX(
                Component.LEFT_ALIGNMENT);
        sidebarPanel.add(transactionsItem);
        JLabel analyticsItem = new JLabel("   ▥  Analytics");

        analyticsItem.setFont(
                new Font("Arial", Font.BOLD, 15));

        analyticsItem.setForeground(Color.WHITE);
        analyticsItem.setBorder(
                BorderFactory.createEmptyBorder(12, 5, 12, 5));

        analyticsItem.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 45));

        analyticsItem.setAlignmentX(Component.LEFT_ALIGNMENT);
        analyticsItem.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        analyticsItem.addMouseListener(
                new java.awt.event.MouseAdapter() {

            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                showAnalyticsWindow();
            }
        });

        sidebarPanel.add(analyticsItem);
        transactionsItem.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        transactionsItem.addMouseListener(
                new java.awt.event.MouseAdapter() {

            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                showTransactionHistory();
            }
        });
        

       

        add(sidebarPanel, BorderLayout.WEST);

        // Transaction form
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        formPanel.setBackground(CARD_BG);

        formPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(225, 231, 240)),
                        BorderFactory.createEmptyBorder(
                                25, 30, 25, 30)));

        JLabel typeLabel = new JLabel("Transaction Type:");
        typeLabel.setFont(new Font("Arial", Font.BOLD, 14));
        typeLabel.setForeground(TEXT_DARK);
        formPanel.add(typeLabel);

        typeBox = new JComboBox<>(
                new String[]{"Income", "Expense"});
        formPanel.add(typeBox);

        JLabel categoryLabel = new JLabel("Category:");
        categoryLabel.setFont(new Font("Arial", Font.BOLD, 14));
        categoryLabel.setForeground(TEXT_DARK);
        formPanel.add(categoryLabel);

        categoryField = new JTextField();
        formPanel.add(categoryField);

        JLabel amountLabel = new JLabel("Amount:");
        amountLabel.setFont(new Font("Arial", Font.BOLD, 14));
        amountLabel.setForeground(TEXT_DARK);
        formPanel.add(amountLabel);

        amountField = new JTextField();
        formPanel.add(amountField);

        JLabel descriptionLabel = new JLabel("Description:");
        descriptionLabel.setFont(new Font("Arial", Font.BOLD, 14));
        descriptionLabel.setForeground(TEXT_DARK);
        formPanel.add(descriptionLabel);

        descriptionField = new JTextField();

        Font inputFont = new Font("Arial", Font.PLAIN, 14);

        categoryField.setFont(inputFont);
        amountField.setFont(inputFont);
        descriptionField.setFont(inputFont);
        typeBox.setFont(inputFont);

        categoryField.setPreferredSize(new Dimension(200, 38));
        amountField.setPreferredSize(new Dimension(200, 38));
        descriptionField.setPreferredSize(new Dimension(200, 38));
        typeBox.setPreferredSize(new Dimension(200, 38));

        categoryField.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(210, 220, 235)),
                        BorderFactory.createEmptyBorder(5, 10, 5, 10)));

        amountField.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(210, 220, 235)),
                        BorderFactory.createEmptyBorder(5, 10, 5, 10)));

        descriptionField.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(210, 220, 235)),
                        BorderFactory.createEmptyBorder(5, 10, 5, 10)));

        formPanel.add(descriptionField);

        JButton saveButton = new JButton("Save Transaction");

        saveButton.setBackground(new Color(30, 64, 175));
        saveButton.setForeground(Color.WHITE);
        saveButton.setFont(new Font("Arial", Font.BOLD, 15));
        saveButton.setFocusPainted(false);
        saveButton.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(30, 64, 175)),
                        BorderFactory.createEmptyBorder(
                                12, 20, 12, 20)));
        saveButton.setOpaque(true);
        saveButton.setCursor(
                new Cursor(Cursor.HAND_CURSOR));
        saveButton.addActionListener(e -> saveTransaction());
        formPanel.add(saveButton);

        // Transaction table
        String[] columns = {
                "ID", "Type", "Category",
                "Amount", "Description", "Date"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        transactionTable = new JTable(tableModel);

        transactionTable.setRowHeight(42);

        transactionTable.setFont(
                new Font("Arial", Font.PLAIN, 14));

        transactionTable.setBackground(Color.WHITE);
        transactionTable.setForeground(TEXT_DARK);

        transactionTable.setShowVerticalLines(false);
        transactionTable.setShowHorizontalLines(true);

        transactionTable.setIntercellSpacing(
                new Dimension(0, 1));

        transactionTable.setSelectionBackground(
                new Color(219, 234, 254));

        transactionTable.setSelectionForeground(TEXT_DARK);
        transactionTable.setGridColor(
                new Color(230, 235, 243));
        transactionTable.setSelectionBackground(
                new Color(219, 234, 254));
        transactionTable.setSelectionForeground(TEXT_DARK);

        transactionTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 14));

        transactionTable.getTableHeader().setBackground(
                SIDEBAR_BG);

        transactionTable.getTableHeader().setForeground(
                Color.WHITE);

        transactionTable.getTableHeader().setPreferredSize(
                new Dimension(0, 45));

        transactionTable.getTableHeader().setReorderingAllowed(false);
        transactionTable.getTableHeader().setBackground(SIDEBAR_BG);
        transactionTable.getTableHeader().setForeground(Color.WHITE);
        transactionTable.getTableHeader().setPreferredSize(
                new Dimension(0, 40));

        // Search field
        JTextField searchField = new JTextField(20);

        searchField.setFont(new Font("Arial", Font.PLAIN, 14));
        searchField.setPreferredSize(new Dimension(250, 35));

        JLabel searchLabel = new JLabel("Search Transactions: ");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 14));
        searchLabel.setForeground(TEXT_DARK);

        JPanel searchPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 10));

        searchPanel.setBackground(APP_BG);
        searchPanel.add(searchLabel);
        searchPanel.add(searchField);

        // Date filter fields
        JLabel fromLabel = new JLabel("From:");
        JTextField fromDateField = new JTextField(8);

        JLabel toLabel = new JLabel("To:");
        JTextField toDateField = new JTextField(8);

        JButton filterButton = new JButton("Apply Filter");
        JButton clearFilterButton = new JButton("Clear");

        searchPanel.add(fromLabel);
        searchPanel.add(fromDateField);
        searchPanel.add(toLabel);
        searchPanel.add(toDateField);
        searchPanel.add(filterButton);
        searchPanel.add(clearFilterButton);

        // Search functionality
        TableRowSorter<DefaultTableModel> sorter =
                new TableRowSorter<>(tableModel);

        transactionTable.setRowSorter(sorter);

        searchField.getDocument().addDocumentListener(
                new javax.swing.event.DocumentListener() {

            private void search() {

                String text = searchField.getText().trim();

                if (text.isEmpty()) {
                    sorter.setRowFilter(null);
                } else {
                    sorter.setRowFilter(
                            RowFilter.regexFilter(
                                    "(?i)" +
                                    java.util.regex.Pattern.quote(text)));
                }
            }

            @Override
            public void insertUpdate(
                    javax.swing.event.DocumentEvent e) {
                search();
            }

            @Override
            public void removeUpdate(
                    javax.swing.event.DocumentEvent e) {
                search();
            }

            @Override
            public void changedUpdate(
                    javax.swing.event.DocumentEvent e) {
                search();
            }
        });

        JScrollPane scrollPane =
                new JScrollPane(transactionTable);

        // Edit and Delete buttons
        JButton editButton = new JButton("Edit Selected");
        JButton deleteButton = new JButton("Delete Selected");

        editButton.setBackground(PRIMARY);
        editButton.setForeground(Color.WHITE);
        editButton.setFont(new Font("Arial", Font.BOLD, 13));
        editButton.setFocusPainted(false);

        deleteButton.setBackground(new Color(220, 53, 69));
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setFont(new Font("Arial", Font.BOLD, 13));
        deleteButton.setFocusPainted(false);

        JPanel actionPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 10, 10));

        actionPanel.setBackground(APP_BG);

        actionPanel.add(editButton);
        actionPanel.add(deleteButton);

        editButton.addActionListener(
                e -> editSelectedTransaction());

        deleteButton.addActionListener(
                e -> deleteSelectedTransaction());

        // Main content panel
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(APP_BG);

        contentPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel topPanel = new JPanel(
                new BorderLayout(0, 10));

        topPanel.setBackground(APP_BG);

        JPanel formContainer = new JPanel(new BorderLayout(0, 12));
        formContainer.setBackground(APP_BG);

        JLabel formHeading = new JLabel("ADD NEW TRANSACTION");

        formHeading.setFont(
                new Font("Arial", Font.BOLD, 18));

        formHeading.setForeground(TEXT_DARK);

        formHeading.setBorder(
                BorderFactory.createEmptyBorder(5, 5, 5, 5));

        formContainer.add(formHeading, BorderLayout.NORTH);
        formContainer.add(formPanel, BorderLayout.CENTER);

        topPanel.add(formContainer, BorderLayout.NORTH);
        topPanel.add(searchPanel, BorderLayout.SOUTH);

        contentPanel.add(topPanel, BorderLayout.NORTH);
        contentPanel.add(scrollPane, BorderLayout.CENTER);
        transactionTable.setVisible(true);
        scrollPane.setVisible(true);
        contentPanel.add(actionPanel, BorderLayout.SOUTH);

        add(contentPanel, BorderLayout.CENTER);

        loadTransactions();
        updateDashboard();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            ExpenseTrackerGUI window =
                    new ExpenseTrackerGUI();

            window.setVisible(true);
        });
    }

    // Save transaction
    private void saveTransaction() {

        try {

            String type = typeBox.getSelectedItem().toString();
            String category = categoryField.getText().trim();
            String amountText = amountField.getText().trim();
            String description = descriptionField.getText().trim();

            if (category.isEmpty() || amountText.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please enter category and amount.");
                return;
            }

            BigDecimal amount = new BigDecimal(amountText);

            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Amount must be greater than zero.");
                return;
            }

            Transaction transaction = new Transaction(
                    type,
                    category,
                    amount,
                    description,
                    LocalDate.now());

            TransactionDAO dao = new TransactionDAO();

            if (dao.addTransaction(transaction)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Transaction saved successfully!");

                loadTransactions();
                updateDashboard();

                categoryField.setText("");
                amountField.setText("");
                descriptionField.setText("");

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Unable to save transaction.");
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid amount.");
        }
    }

    // Load transactions
    private void loadTransactions() {

        tableModel.setRowCount(0);

        TransactionDAO dao = new TransactionDAO();

        java.util.List<Transaction> transactions =
                dao.getAllTransactions();

        for (Transaction t : transactions) {

            Object[] row = {
                    t.getId(),
                    t.getType(),
                    t.getCategory(),
                    t.getAmount(),
                    t.getDescription(),
                    t.getTransactionDate()
            };

            tableModel.addRow(row);
        }
    }

    // Update dashboard
    private void updateDashboard() {

        TransactionDAO dao = new TransactionDAO();

        BigDecimal income = dao.getTotalIncome();
        BigDecimal expenses = dao.getTotalExpenses();
        BigDecimal balance = dao.getCurrentBalance();

        incomeLabel.setText("Total Income: ₹" + income);
        expenseLabel.setText("Total Expenses: ₹" + expenses);
        balanceLabel.setText("Balance: ₹" + balance);
    }

    // Edit transaction
    private void editSelectedTransaction() {

        int selectedRow = transactionTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a transaction to edit.");
            return;
        }

        int modelRow =
                transactionTable.convertRowIndexToModel(selectedRow);

        int id = (int) tableModel.getValueAt(modelRow, 0);

        TransactionDAO dao = new TransactionDAO();

        java.util.List<Transaction> transactions =
                dao.getAllTransactions();

        Transaction selectedTransaction = null;

        for (Transaction t : transactions) {

            if (t.getId() == id) {
                selectedTransaction = t;
                break;
            }
        }

        if (selectedTransaction == null) {
            return;
        }

        String category = JOptionPane.showInputDialog(
                this,
                "Enter category:",
                selectedTransaction.getCategory());

        if (category == null || category.trim().isEmpty()) {
            return;
        }

        String amountText = JOptionPane.showInputDialog(
                this,
                "Enter amount:",
                selectedTransaction.getAmount());

        if (amountText == null) {
            return;
        }

        try {

            BigDecimal amount =
                    new BigDecimal(amountText.trim());

            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Amount must be greater than zero.");
                return;
            }

            Transaction updated = new Transaction(
                    selectedTransaction.getType(),
                    category.trim(),
                    amount,
                    selectedTransaction.getDescription(),
                    selectedTransaction.getTransactionDate());

            updated.setId(id);

            if (dao.updateTransaction(updated)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Transaction updated successfully!");

                loadTransactions();
                updateDashboard();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Unable to update transaction.");
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid amount.");
        }
    }

    // Delete transaction
    private void deleteSelectedTransaction() {

        int selectedRow = transactionTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a transaction to delete.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this transaction?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        int modelRow =
                transactionTable.convertRowIndexToModel(selectedRow);

        int id = (int) tableModel.getValueAt(modelRow, 0);

        TransactionDAO dao = new TransactionDAO();

        if (dao.deleteTransaction(id)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Transaction deleted successfully!");

            loadTransactions();
            updateDashboard();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to delete transaction.");
        }
    }
    private void showTransactionHistory() {

        JFrame historyFrame = new JFrame("Transaction History");

        historyFrame.setSize(800, 450);
        historyFrame.setLocationRelativeTo(this);

        String[] columns = {
            "ID", "Type", "Category",
            "Amount", "Description", "Date"
        };

        DefaultTableModel historyModel =
                new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable historyTable = new JTable(historyModel);

        historyTable.setRowHeight(30);

        TransactionDAO dao = new TransactionDAO();

        java.util.List<Transaction> transactions =
                dao.getAllTransactions();

        for (Transaction t : transactions) {

            historyModel.addRow(new Object[] {
                t.getId(),
                t.getType(),
                t.getCategory(),
                t.getAmount(),
                t.getDescription(),
                t.getTransactionDate()
            });
        }

        historyFrame.add(
                new JScrollPane(historyTable),
                BorderLayout.CENTER);

        historyFrame.setVisible(true);
    }
    private void showAnalyticsWindow() {

        JFrame analyticsFrame =
                new JFrame("Personal Finance - Analytics");

        analyticsFrame.setSize(850, 550);
        analyticsFrame.setLocationRelativeTo(this);
        analyticsFrame.setLayout(new BorderLayout());

        JPanel headingPanel = new JPanel();
        headingPanel.setBackground(APP_BG);

        JLabel heading = new JLabel("FINANCIAL ANALYTICS");

        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setForeground(SIDEBAR_BG);

        headingPanel.add(heading);

        analyticsFrame.add(headingPanel, BorderLayout.NORTH);
        JPanel summaryPanel = new JPanel(new GridLayout(1, 3, 15, 15));
        summaryPanel.setBackground(APP_BG);
        summaryPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 20, 15, 20));

        TransactionDAO summaryDAO = new TransactionDAO();

        JLabel totalIncome = new JLabel(
                "INCOME  ₹" + summaryDAO.getTotalIncome(),
                JLabel.CENTER);

        JLabel totalExpense = new JLabel(
                "EXPENSES  ₹" + summaryDAO.getTotalExpenses(),
                JLabel.CENTER);

        JLabel currentBalance = new JLabel(
                "BALANCE  ₹" + summaryDAO.getCurrentBalance(),
                JLabel.CENTER);

        JLabel[] summaryLabels = {
            totalIncome, totalExpense, currentBalance
        };

        for (JLabel label : summaryLabels) {
            label.setOpaque(true);
            label.setBackground(Color.WHITE);
            label.setForeground(SIDEBAR_BG);
            label.setFont(new Font("Arial", Font.BOLD, 17));
            label.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(220, 226, 235)),
                    BorderFactory.createEmptyBorder(20, 5, 20, 5)));
            summaryPanel.add(label);
        }

        analyticsFrame.add(summaryPanel, BorderLayout.SOUTH);


     // Get expense data from MySQL
     Map<String, Double> categoryTotals = new LinkedHashMap<>();

     TransactionDAO dao = new TransactionDAO();

     java.util.List<Transaction> transactions =
             dao.getAllTransactions();

     double totalExpenses = 0;

     for (Transaction t : transactions) {

         if (t.getType().equalsIgnoreCase("Expense")) {

             String category = t.getCategory();
             double amount = t.getAmount().doubleValue();

             categoryTotals.put(
                     category,
                     categoryTotals.getOrDefault(category, 0.0) + amount);

             totalExpenses += amount;
         }
     }

     final double total = totalExpenses;

     JPanel chartPanel = new JPanel() {

         private final Color[] chartColors = {
             new Color(37, 99, 235),
             new Color(22, 163, 74),
             new Color(239, 100, 97),
             new Color(147, 51, 234),
             new Color(234, 179, 8),
             new Color(14, 165, 233)
         };

         @Override
         protected void paintComponent(Graphics g) {

             super.paintComponent(g);

             Graphics2D g2 = (Graphics2D) g.create();

             g2.setRenderingHint(
                     RenderingHints.KEY_ANTIALIASING,
                     RenderingHints.VALUE_ANTIALIAS_ON);

             g2.setFont(new Font("Arial", Font.BOLD, 19));
             g2.setColor(SIDEBAR_BG);
             g2.drawString("Expense Breakdown", 35, 35);

             if (total == 0) {
                 g2.setFont(new Font("Arial", Font.PLAIN, 16));
                 g2.drawString(
                         "No expense records available yet.",
                         35, 90);
                 g2.dispose();
                 return;
             }

             int x = 65;
             int y = 90;
             int size = 260;

             int startAngle = 90;
             int colorIndex = 0;

             for (Map.Entry<String, Double> entry :
                     categoryTotals.entrySet()) {

                 int angle = (int) Math.round(
                         entry.getValue() / total * 360);

                 g2.setColor(
                         chartColors[colorIndex % chartColors.length]);

                 g2.fillArc(
                         x, y, size, size,
                         startAngle, -angle);

                 startAngle -= angle;
                 colorIndex++;
             }

             int legendY = 115;
             colorIndex = 0;

             g2.setFont(new Font("Arial", Font.BOLD, 15));

             for (Map.Entry<String, Double> entry :
                     categoryTotals.entrySet()) {

                 Color color =
                         chartColors[colorIndex % chartColors.length];

                 g2.setColor(color);
                 g2.fillRoundRect(390, legendY - 13, 16, 16, 5, 5);

                 double percentage =
                         entry.getValue() / total * 100;

                 g2.setColor(TEXT_DARK);

                 g2.drawString(
                         entry.getKey() + " - ₹"
                         + String.format("%.2f", entry.getValue())
                         + " (" + String.format("%.1f", percentage) + "%)",
                         420, legendY);

                 legendY += 38;
                 colorIndex++;
             }

             g2.setFont(new Font("Arial", Font.BOLD, 17));
             g2.setColor(PRIMARY);

             g2.drawString(
                     "Total Expenses: ₹" + String.format("%.2f", total),
                     390, legendY + 25);

             g2.dispose();
         }
     };

     chartPanel.setBackground(Color.WHITE);

     analyticsFrame.add(chartPanel, BorderLayout.CENTER);

        analyticsFrame.setVisible(true);
    }
}