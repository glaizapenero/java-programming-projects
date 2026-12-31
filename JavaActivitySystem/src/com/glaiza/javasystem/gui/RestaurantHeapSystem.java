package com.glaiza.javasystem.gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.PriorityQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class RestaurantHeapSystem extends JFrame {

    private PriorityQueue<FoodOrder> orderHeap;
    private JTextField nameField, itemField, timeField;
    private JTable orderTable;
    private DefaultTableModel tableModel;

    public RestaurantHeapSystem() {

        orderHeap = new PriorityQueue<>(
            Comparator.comparingInt(FoodOrder::getPriorityTime)
        );

        setTitle("Restaurant Priority Order System (Heap-based)");
        setSize(750, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // TOP PANEL: INPUT FORM
        JPanel inputPanel = new JPanel(new GridLayout(2, 4, 8, 8));
        inputPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        inputPanel.setBackground(new Color(245, 245, 245));

        nameField = new JTextField();
        itemField = new JTextField();
        timeField = new JTextField();

        inputPanel.add(new JLabel("Customer Name:"));
        inputPanel.add(new JLabel("Food Item:"));
        inputPanel.add(new JLabel("Prep Time (Mins - Heap Key):"));
        inputPanel.add(new JLabel("Action:"));

        inputPanel.add(nameField);
        inputPanel.add(itemField);
        inputPanel.add(timeField);

        JButton addButton = new JButton("Add Order (Push)");
        addButton.setBackground(new Color(46, 139, 87));
        addButton.setForeground(Color.WHITE);
        inputPanel.add(addButton);

        add(inputPanel, BorderLayout.NORTH);

        // CENTER PANEL: ORDER TABLE
        tableModel = new DefaultTableModel(
            new String[]{"Customer", "Food Item", "Prep Time (Mins)"}, 0
        );

        orderTable = new JTable(tableModel);
        add(new JScrollPane(orderTable), BorderLayout.CENTER);

        // BOTTOM PANEL: PROCESS BUTTON
        JPanel controlPanel = new JPanel();
        controlPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        JButton processButton =
            new JButton("Process Next Quick Order (Pop Heap)");

        processButton.setBackground(new Color(220, 20, 60));
        processButton.setForeground(Color.WHITE);

        controlPanel.add(processButton);
        add(controlPanel, BorderLayout.SOUTH);

        // EVENT LISTENERS
        addButton.addActionListener(e -> addOrderToHeap());
        processButton.addActionListener(e -> processNextOrder());

        refreshTable();
    }

    private void addOrderToHeap() {

        String name = nameField.getText().trim();
        String item = itemField.getText().trim();
        String timeStr = timeField.getText().trim();

        if (name.isEmpty() || item.isEmpty() || timeStr.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Please fill in all fields!",
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        try {
            int time = Integer.parseInt(timeStr);

            if (time <= 0) {
                JOptionPane.showMessageDialog(
                    this,
                    "Prep time must be greater than zero!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            FoodOrder newOrder = new FoodOrder(name, item, time);

            // PUSH: Insert into PriorityQueue
            orderHeap.add(newOrder);

            refreshTable();

            nameField.setText("");
            itemField.setText("");
            timeField.setText("");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Prep time must be a valid number!",
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void processNextOrder() {

        if (orderHeap.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "No orders left in the queue!",
                "Information",
                JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        // POP: Extract minimum/root element
        FoodOrder nextOrder = orderHeap.poll();

        JOptionPane.showMessageDialog(
            this,
            "Now Preparing:\nCustomer: " +
            nextOrder.getCustomerName() +
            "\nItem: " + nextOrder.getFoodItem() +
            "\nPrep Time: " + nextOrder.getPriorityTime() + " mins",
            "Order Processed",
            JOptionPane.INFORMATION_MESSAGE
        );

        refreshTable();
    }

    private void refreshTable() {

        tableModel.setRowCount(0);

        // Display orders in ascending preparation-time order
        ArrayList<FoodOrder> sortedOrders =
            new ArrayList<>(orderHeap);

        Collections.sort(
            sortedOrders,
            Comparator.comparingInt(FoodOrder::getPriorityTime)
        );

        for (FoodOrder order : sortedOrders) {
            tableModel.addRow(new Object[]{
                order.getCustomerName(),
                order.getFoodItem(),
                order.getPriorityTime()
            });
        }
    }

    // FOOD ORDER CLASS
    private static class FoodOrder {

        private String customerName;
        private String foodItem;
        private int priorityTime;

        public FoodOrder(String customerName,
                         String foodItem,
                         int priorityTime) {
            this.customerName = customerName;
            this.foodItem = foodItem;
            this.priorityTime = priorityTime;
        }

        public String getCustomerName() {
            return customerName;
        }

        public String getFoodItem() {
            return foodItem;
        }

        public int getPriorityTime() {
            return priorityTime;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new RestaurantHeapSystem().setVisible(true);
        });
    }
}
