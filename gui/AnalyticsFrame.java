package com.unbroke.gui;

import com.unbroke.management.TransactionManager;
import com.unbroke.management.AnalyticsManager;
import com.unbroke.model.User;

import javax.swing.*;
import java.awt.*;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.general.DefaultPieDataset;

public class AnalyticsFrame extends JFrame {

    private TransactionManager transactionManager;
    private AnalyticsManager analyticsManager;

    private User user;

    public AnalyticsFrame(User user) {

        this.user = user;

        transactionManager
                = new TransactionManager(user.getUserId());

        analyticsManager
                = new AnalyticsManager(transactionManager);

        setTitle("UnBroke - Financial Analytics");
        setSize(1100, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(
                new BorderLayout(10, 10)
        );

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        // Financial Summary
        JPanel infoPanel = new JPanel(
                new GridLayout(1, 3, 10, 10)
        );

        JLabel incomeLabel = new JLabel(
                "Income: ৳"
                + String.format("%.2f",
                        analyticsManager.getTotalIncome())
        );

        JLabel expenseLabel = new JLabel(
                "Expense: ৳"
                + String.format("%.2f",
                        analyticsManager.getTotalExpense())
        );

        JLabel balanceLabel = new JLabel(
                "Balance: ৳"
                + String.format("%.2f",
                        analyticsManager.getBalance())
        );

        incomeLabel.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        expenseLabel.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        balanceLabel.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        infoPanel.add(incomeLabel);
        infoPanel.add(expenseLabel);
        infoPanel.add(balanceLabel);

        mainPanel.add(infoPanel, BorderLayout.NORTH);

        // Category-wise Pie Chart
        DefaultPieDataset<String> categoryDataset
                = new DefaultPieDataset<>();

        analyticsManager.getExpenseByCategory().forEach(
                (category, amount)
                -> categoryDataset.setValue(category, amount)
        );

        JFreeChart categoryChart
                = ChartFactory.createPieChart(
                        "Expenses by Category",
                        categoryDataset,
                        true,
                        true,
                        false
                );

        ChartPanel categoryChartPanel
                = new ChartPanel(categoryChart);

        // Account-wise Pie Chart
        DefaultPieDataset<String> accountDataset
                = new DefaultPieDataset<>();

        analyticsManager.getExpenseByAccount().forEach(
                (account, amount)
                -> accountDataset.setValue(account, amount)
        );

        JFreeChart accountChart
                = ChartFactory.createPieChart(
                        "Expenses by Account",
                        accountDataset,
                        true,
                        true,
                        false
                );

        ChartPanel accountChartPanel
                = new ChartPanel(accountChart);

        // Show Both Charts Side by Side
        JPanel chartPanel = new JPanel(
                new GridLayout(1, 2, 10, 10)
        );

        chartPanel.add(categoryChartPanel);
        chartPanel.add(accountChartPanel);

        mainPanel.add(chartPanel, BorderLayout.CENTER);

        add(mainPanel);

        setVisible(true);
    }
}
