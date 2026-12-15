package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

import model.User;
import model.Transaction;
import model.Expense;
import model.Account;
import management.TransactionManager;
import management.AccountManager;

public class AnalyticsFrame extends JFrame {

    private TransactionManager transactionManager;
    private AccountManager accountManager;

    private JLabel incomeLabel;
    private JLabel expenseLabel;
    private JLabel balanceLabel;
    private JLabel accountBalanceLabel;

    private JComboBox<String> typeBox;
    private JTextField searchField;

    private DefaultTableModel tableModel;

    public AnalyticsFrame(User user) {
        transactionManager = new TransactionManager(user.getUserId());
        accountManager = new AccountManager(user.getUserId());

        GUIStyle.styleFrame(this, "Financial Details");

        JPanel topPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        topPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));

        incomeLabel = new JLabel();
        expenseLabel = new JLabel();
        balanceLabel = new JLabel();
        accountBalanceLabel = new JLabel();

        Font summaryFont = new Font("Arial", Font.BOLD, 17);
        incomeLabel.setFont(summaryFont);
        expenseLabel.setFont(summaryFont);
        balanceLabel.setFont(summaryFont);
        accountBalanceLabel.setFont(summaryFont);

        topPanel.add(incomeLabel);
        topPanel.add(expenseLabel);
        topPanel.add(balanceLabel);
        topPanel.add(accountBalanceLabel);
        add(topPanel, BorderLayout.NORTH);

        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        typeBox = new JComboBox<>(new String[]{"All", "INCOME", "EXPENSE"});
        searchField = new JTextField(18);

        JButton searchButton = new JButton("Search");
        JButton refreshButton = new JButton("Refresh");

        filterPanel.add(new JLabel("Transaction Type:"));
        filterPanel.add(typeBox);
        filterPanel.add(new JLabel("Search:"));
        filterPanel.add(searchField);
        filterPanel.add(searchButton);
        filterPanel.add(refreshButton);

        String[] columns = {"Date", "Type", "Category", "Amount", "Account"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable transactionTable = new JTable(tableModel);
        transactionTable.setRowHeight(27);
        transactionTable.setFont(new Font("Arial", Font.PLAIN, 13));
        transactionTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(filterPanel, BorderLayout.NORTH);
        centerPanel.add(new JScrollPane(transactionTable), BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        searchButton.addActionListener(e -> refreshTable());
        typeBox.addActionListener(e -> refreshTable());
        refreshButton.addActionListener(e -> {
            typeBox.setSelectedIndex(0);
            searchField.setText("");
            refreshData();
        });

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(closeButton);
        add(bottomPanel, BorderLayout.SOUTH);

        refreshData();
    }

    private void refreshData() {
        double totalIncome = transactionManager.getTotalIncome();
        double totalExpense = transactionManager.getTotalExpense();

        accountManager.loadAccounts();
        double accountBalance = 0;
        ArrayList<Account> accounts = accountManager.getAccounts();

        for (Account account : accounts) {
            accountBalance += account.getBalance();
        }

        incomeLabel.setText("Total Income: " + String.format("%.2f", totalIncome));
        expenseLabel.setText("Total Expense: " + String.format("%.2f", totalExpense));
        balanceLabel.setText("Net Income: "
                + String.format("%.2f", totalIncome - totalExpense));
        accountBalanceLabel.setText("Current Account Balance: "
                + String.format("%.2f", accountBalance));

        refreshTable();
    }

    private void refreshTable() {
        tableModel.setRowCount(0);

        String selectedType = (String) typeBox.getSelectedItem();
        String keyword = searchField.getText().trim().toLowerCase();

        ArrayList<Transaction> transactions = transactionManager.getTransactions();

        for (Transaction transaction : transactions) {
            String type = transaction.getType();
            String category = transaction.getCategory();
            String accountName = "-";

            if (transaction instanceof Expense) {
                accountName = ((Expense) transaction).getAccountName();
            }

            if (!"All".equals(selectedType) && !type.equals(selectedType)) {
                continue;
            }

            if (!category.toLowerCase().contains(keyword)
                    && !type.toLowerCase().contains(keyword)
                    && !accountName.toLowerCase().contains(keyword)
                    && !transaction.getDate().toLowerCase().contains(keyword)) {
                continue;
            }

            tableModel.addRow(new Object[]{
                transaction.getDate(),
                type,
                category,
                String.format("%.2f", transaction.getAmount()),
                accountName
            });
        }
    }
}
