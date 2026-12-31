package com.glaiza.javasystem.LinkedListApp;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import javax.swing.table.DefaultTableModel;

public class InventoryGUIApp extends JFrame {

    private InventoryLinkedList inventory = new InventoryLinkedList();

    private DefaultTableModel tableModel;

    private JTextField txtId;
    private JTextField txtName;
    private JTextField txtQty;
    private JTextField txtPrice;

    public InventoryGUIApp() {

        setTitle("Linked List Inventory System");
        setSize(700, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Product Details Panel
        JPanel panelForm = new JPanel(new GridLayout(5, 2, 5, 5));

        panelForm.setBorder(
            BorderFactory.createTitledBorder("Product Details")
        );

        panelForm.add(new JLabel("Product ID:"));

        txtId = new JTextField();
        panelForm.add(txtId);

        panelForm.add(new JLabel("Product Name:"));

        txtName = new JTextField();
        panelForm.add(txtName);

        panelForm.add(new JLabel("Quantity:"));

        txtQty = new JTextField();
        panelForm.add(txtQty);

        panelForm.add(new JLabel("Price ($):"));

        txtPrice = new JTextField();
        panelForm.add(txtPrice);

        JButton btnAdd = new JButton("Add to Inventory");
        JButton btnDelete = new JButton("Delete Selected ID");

        panelForm.add(btnAdd);
        panelForm.add(btnDelete);

        add(panelForm, BorderLayout.NORTH);

        // Inventory Table
        tableModel = new DefaultTableModel(
            new String[]{"ID", "Name", "Quantity", "Price"}, 0
        );

        JTable table = new JTable(tableModel);

        add(new JScrollPane(table), BorderLayout.CENTER);

        // ADD BUTTON
        btnAdd.addActionListener(e -> {

            try {

                String id = txtId.getText().trim();
                String name = txtName.getText().trim();

                if (id.isEmpty() || name.isEmpty()
                        || txtQty.getText().trim().isEmpty()
                        || txtPrice.getText().trim().isEmpty()) {

                    JOptionPane.showMessageDialog(
                        this,
                        "All fields are required!",
                        "Input Error",
                        JOptionPane.WARNING_MESSAGE
                    );

                    return;
                }

                int qty = Integer.parseInt(txtQty.getText().trim());
                double price = Double.parseDouble(txtPrice.getText().trim());

                if (qty < 0 || price < 0) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Quantity and Price cannot be negative.",
                        "Input Error",
                        JOptionPane.WARNING_MESSAGE
                    );

                    return;
                }

                Product product = new Product(id, name, qty, price);

                inventory.add(product);

                inventory.populateTable(tableModel);

                clearFields();

                JOptionPane.showMessageDialog(
                    this,
                    "Product added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
                );

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid numbers for Quantity and Price.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });

        // DELETE BUTTON
        btnDelete.addActionListener(e -> {

            String id = txtId.getText().trim();

            if (id.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Enter the Product ID in the ID field to delete.",
                    "Input Error",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            boolean removed = inventory.delete(id);

            if (removed) {

                inventory.populateTable(tableModel);

                clearFields();

                JOptionPane.showMessageDialog(
                    this,
                    "Product deleted successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
                );

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Product ID not found.",
                    "Deletion Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });
    }

    // Clear input fields
    private void clearFields() {

        txtId.setText("");
        txtName.setText("");
        txtQty.setText("");
        txtPrice.setText("");

        txtId.requestFocus();
    }

    // Main Method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            InventoryGUIApp app = new InventoryGUIApp();

            app.setVisible(true);
        });
    }
}
