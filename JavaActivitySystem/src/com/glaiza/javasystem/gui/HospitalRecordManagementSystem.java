package com.glaiza.javasystem.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;

public class HospitalRecordManagementSystem extends JFrame {

    private DefaultTableModel model;
    private JTable table;
    private JButton btnAdd, btnUpdate, btnDelete, btnExit;

    private static final String FILE_PATH = "hospital_records.txt";

    public HospitalRecordManagementSystem() {

        setTitle("Hospital Records");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new GridLayout(4, 1, 5, 5));

        btnAdd = new JButton("Add Record");
        btnUpdate = new JButton("Update Record");
        btnDelete = new JButton("Delete Record");
        btnExit = new JButton("Exit");

        leftPanel.add(btnAdd);
        leftPanel.add(btnUpdate);
        leftPanel.add(btnDelete);
        leftPanel.add(btnExit);

        add(leftPanel, BorderLayout.WEST);

        String[] columns = {
                "First Name",
                "Last Name",
                "Birthday",
                "Blood Type",
                "Reason",
                "Department"
        };

        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        loadRecordsFromFile();

        btnAdd.addActionListener(e -> openAddRecordFrame());
        btnUpdate.addActionListener(e -> openUpdateRecordFrame());
        btnDelete.addActionListener(e -> deleteSelectedRecord());
        btnExit.addActionListener(e -> System.exit(0));
    }

    private void openAddRecordFrame() {

        JDialog dialog = new JDialog(this, "Add Record", true);
        dialog.setSize(400, 350);
        dialog.setLayout(new GridLayout(7, 2, 5, 5));
        dialog.setLocationRelativeTo(this);

        JTextField txtFirst = new JTextField();
        JTextField txtLast = new JTextField();
        JTextField txtBirthday = new JTextField();
        JTextField txtBlood = new JTextField();
        JTextField txtReason = new JTextField();
        JTextField txtDepartment = new JTextField();

        JButton btnSave = new JButton("Save");

        dialog.add(new JLabel("First Name:"));
        dialog.add(txtFirst);
        dialog.add(new JLabel("Last Name:"));
        dialog.add(txtLast);
        dialog.add(new JLabel("Birthday (MM/DD/YYYY):"));
        dialog.add(txtBirthday);
        dialog.add(new JLabel("Blood Type:"));
        dialog.add(txtBlood);
        dialog.add(new JLabel("Reason:"));
        dialog.add(txtReason);
        dialog.add(new JLabel("Department:"));
        dialog.add(txtDepartment);
        dialog.add(new JLabel(""));
        dialog.add(btnSave);

        btnSave.addActionListener(e -> {

            if (txtFirst.getText().isEmpty() || txtLast.getText().isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Please fill required fields.");
                return;
            }

            String[] row = {
                    txtFirst.getText(),
                    txtLast.getText(),
                    txtBirthday.getText(),
                    txtBlood.getText(),
                    txtReason.getText(),
                    txtDepartment.getText()
            };

            model.addRow(row);
            saveRecordToFile(row);

            JOptionPane.showMessageDialog(dialog, "Record Added Successfully!");
            dialog.dispose();
        });

        dialog.setVisible(true);
    }

    private void openUpdateRecordFrame() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select a record to update.");
            return;
        }

        JDialog dialog = new JDialog(this, "Update Record", true);
        dialog.setSize(400, 350);
        dialog.setLayout(new GridLayout(7, 2, 5, 5));
        dialog.setLocationRelativeTo(this);

        JTextField txtFirst = new JTextField(model.getValueAt(selectedRow, 0).toString());
        JTextField txtLast = new JTextField(model.getValueAt(selectedRow, 1).toString());
        JTextField txtBirthday = new JTextField(model.getValueAt(selectedRow, 2).toString());
        JTextField txtBlood = new JTextField(model.getValueAt(selectedRow, 3).toString());
        JTextField txtReason = new JTextField(model.getValueAt(selectedRow, 4).toString());
        JTextField txtDepartment = new JTextField(model.getValueAt(selectedRow, 5).toString());

        JButton btnSave = new JButton("Save Changes");

        dialog.add(new JLabel("First Name:"));
        dialog.add(txtFirst);
        dialog.add(new JLabel("Last Name:"));
        dialog.add(txtLast);
        dialog.add(new JLabel("Birthday (MM/DD/YYYY):"));
        dialog.add(txtBirthday);
        dialog.add(new JLabel("Blood Type:"));
        dialog.add(txtBlood);
        dialog.add(new JLabel("Reason:"));
        dialog.add(txtReason);
        dialog.add(new JLabel("Department:"));
        dialog.add(txtDepartment);
        dialog.add(new JLabel(""));
        dialog.add(btnSave);

        btnSave.addActionListener(e -> {

            model.setValueAt(txtFirst.getText(), selectedRow, 0);
            model.setValueAt(txtLast.getText(), selectedRow, 1);
            model.setValueAt(txtBirthday.getText(), selectedRow, 2);
            model.setValueAt(txtBlood.getText(), selectedRow, 3);
            model.setValueAt(txtReason.getText(), selectedRow, 4);
            model.setValueAt(txtDepartment.getText(), selectedRow, 5);

            saveTableToFile();

            JOptionPane.showMessageDialog(dialog, "Record Updated Successfully!");
            dialog.dispose();
        });

        dialog.setVisible(true);
    }

    private void deleteSelectedRecord() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow >= 0) {
            model.removeRow(selectedRow);
            saveTableToFile();
            JOptionPane.showMessageDialog(this, "Record Deleted Successfully!");
        } else {
            JOptionPane.showMessageDialog(this, "Please select a record to delete.");
        }
    }

    private void saveRecordToFile(String[] data) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            writer.write(String.join(",", data));
            writer.newLine();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    private void loadRecordsFromFile() {

        File file = new File(FILE_PATH);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                model.addRow(line.split(","));
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    private void saveTableToFile() {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (int i = 0; i < model.getRowCount(); i++) {
                for (int j = 0; j < model.getColumnCount(); j++) {
                    writer.write(model.getValueAt(i, j).toString());
                    if (j < model.getColumnCount() - 1)
                        writer.write(",");
                }
                writer.newLine();
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new HospitalRecordManagementSystem().setVisible(true));
    }
}