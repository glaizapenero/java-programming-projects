package com.glaiza.javasystem.gui;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.io.*;

public class ContactManagementSystem extends JFrame {

    final static String FILE = "contacts.txt";

    DefaultTableModel model;
    JTable table;

    JPanel btnPanel = new JPanel();
    JButton addBtn = new JButton("Add Record");
    JButton updateBtn = new JButton("Update Record");
    JButton deleteBtn = new JButton("Delete Record");
    JButton exitBtn = new JButton("Exit");

    public ContactManagementSystem() {

        setTitle("Contact Management System");
        setSize(1200, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        btnPanel.setLayout(new GridLayout(4, 1, 5, 5));
        btnPanel.add(addBtn);
        btnPanel.add(updateBtn);
        btnPanel.add(deleteBtn);
        btnPanel.add(exitBtn);

        String[] columns = {
                "Contact ID",
                "First Name",
                "Last Name",
                "Phone Number",
                "Email Address",
                "Company",
                "Notes"
        };

        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(table);

        add(btnPanel, BorderLayout.WEST);
        add(scrollPane, BorderLayout.CENTER);

        loadRecordsFromFile();

        addBtn.addActionListener(e -> showAddPane());
        updateBtn.addActionListener(e -> showUpdatePane());
        deleteBtn.addActionListener(e -> showDeletePane());
        exitBtn.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    void showDeletePane() {
        int rowAt = table.getSelectedRow();
        if (rowAt == -1) {
            JOptionPane.showMessageDialog(this, "Please select a record to delete.");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this contact?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            model.removeRow(rowAt);
            saveTableToFile();
        }
    }

    void showUpdatePane() {
        int rowAt = table.getSelectedRow();
        if (rowAt == -1) {
            JOptionPane.showMessageDialog(this, "Please select a record to update.");
            return;
        }

        JFrame updatePane = new JFrame("Update Contact");
        updatePane.setSize(500, 400);
        updatePane.setLocationRelativeTo(this);
        updatePane.setLayout(new GridLayout(8, 2, 5, 5));

        JTextField idField = new JTextField(model.getValueAt(rowAt, 0).toString());
        JTextField firstNameField = new JTextField(model.getValueAt(rowAt, 1).toString());
        JTextField lastNameField = new JTextField(model.getValueAt(rowAt, 2).toString());
        JTextField phoneField = new JTextField(model.getValueAt(rowAt, 3).toString());
        JTextField emailField = new JTextField(model.getValueAt(rowAt, 4).toString());
        JTextField companyField = new JTextField(model.getValueAt(rowAt, 5).toString());
        JTextField notesField = new JTextField(model.getValueAt(rowAt, 6).toString());

        updatePane.add(new JLabel("Contact ID:"));
        updatePane.add(idField);
        updatePane.add(new JLabel("First Name:"));
        updatePane.add(firstNameField);
        updatePane.add(new JLabel("Last Name:"));
        updatePane.add(lastNameField);
        updatePane.add(new JLabel("Phone Number:"));
        updatePane.add(phoneField);
        updatePane.add(new JLabel("Email Address:"));
        updatePane.add(emailField);
        updatePane.add(new JLabel("Company:"));
        updatePane.add(companyField);
        updatePane.add(new JLabel("Notes:"));
        updatePane.add(notesField);

        JButton submitBtn = new JButton("Save");
        updatePane.add(new JLabel(""));
        updatePane.add(submitBtn);

        submitBtn.addActionListener(e -> {
            model.setValueAt(idField.getText(), rowAt, 0);
            model.setValueAt(firstNameField.getText(), rowAt, 1);
            model.setValueAt(lastNameField.getText(), rowAt, 2);
            model.setValueAt(phoneField.getText(), rowAt, 3);
            model.setValueAt(emailField.getText(), rowAt, 4);
            model.setValueAt(companyField.getText(), rowAt, 5);
            model.setValueAt(notesField.getText(), rowAt, 6);
            saveTableToFile();
            updatePane.dispose();
        });

        updatePane.setVisible(true);
    }

    void showAddPane() {
        JFrame addPane = new JFrame("Add Contact");
        addPane.setSize(500, 400);
        addPane.setLocationRelativeTo(this);
        addPane.setLayout(new GridLayout(8, 2, 5, 5));

        JTextField idField = new JTextField();
        JTextField firstNameField = new JTextField();
        JTextField lastNameField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField companyField = new JTextField();
        JTextField notesField = new JTextField();

        addPane.add(new JLabel("Contact ID:"));
        addPane.add(idField);
        addPane.add(new JLabel("First Name:"));
        addPane.add(firstNameField);
        addPane.add(new JLabel("Last Name:"));
        addPane.add(lastNameField);
        addPane.add(new JLabel("Phone Number:"));
        addPane.add(phoneField);
        addPane.add(new JLabel("Email Address:"));
        addPane.add(emailField);
        addPane.add(new JLabel("Company:"));
        addPane.add(companyField);
        addPane.add(new JLabel("Notes:"));
        addPane.add(notesField);

        JButton submitBtn = new JButton("Save");
        addPane.add(new JLabel(""));
        addPane.add(submitBtn);

        submitBtn.addActionListener(e -> {
            String[] newRecord = {
                    idField.getText(),
                    firstNameField.getText(),
                    lastNameField.getText(),
                    phoneField.getText(),
                    emailField.getText(),
                    companyField.getText(),
                    notesField.getText()
            };
            model.addRow(newRecord);
            saveTableToFile();
            addPane.dispose();
        });

        addPane.setVisible(true);
    }

    public void saveTableToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE))) {
            for (int row = 0; row < model.getRowCount(); row++) {
                StringBuilder sb = new StringBuilder();
                for (int col = 0; col < model.getColumnCount(); col++) {
                    sb.append(model.getValueAt(row, col));
                    if (col < model.getColumnCount() - 1) sb.append(",");
                }
                writer.write(sb.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving file: " + e.getMessage());
        }
    }

    public void loadRecordsFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                model.addRow(parts);
            }
        } catch (IOException e) {
            System.out.println("No existing records file found. Starting fresh.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ContactManagementSystem::new);
    }
}