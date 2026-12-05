package com.unbroke.gui;

import com.unbroke.management.TransactionManager;
import com.unbroke.management.AnalyticsManager;

import javax.swing.*;
import java.awt.*;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.general.DefaultPieDataset;

public class AnalyticsFrame extends JFrame {

    private TransactionManager transactionManager;
    private AnalyticsManager analyticsManager;

    public AnalyticsFrame() {

        transactionManager = new TransactionManager();
        analyticsManager = new AnalyticsManager(transactionManager);

        setTitle("UnBroke - Financial Analytics");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());

        JPanel infoPanel = new JPanel(new GridLayout(1, 3, 10, 10));

        JLabel incomeLabel = new JLabel(
                "Income: " + analyticsManager.getTotalIncome()
        );

        JLabel expenseLabel = new JLabel(
                "Expense: " + analyticsManager.getTotalExpense()
        );

        JLabel balanceLabel = new JLabel(
                "Balance: " + analyticsManager.getBalance()
        );

        infoPanel.add(incomeLabel);
        infoPanel.add(expenseLabel);
        infoPanel.add(balanceLabel);

        mainPanel.add(infoPanel, BorderLayout.NORTH);

        DefaultPieDataset dataset = new DefaultPieDataset();

        analyticsManager.getExpenseByCategory().forEach(
                (category, amount) -> dataset.setValue(category, amount)
        );

        JFreeChart chart = ChartFactory.createPieChart(
                "Expenses by Category",
                dataset,
                true,
                true,
                false
        );

        ChartPanel chartPanel = new ChartPanel(chart);

        mainPanel.add(chartPanel, BorderLayout.CENTER);

        add(mainPanel);

        setVisible(true);
    }
}
