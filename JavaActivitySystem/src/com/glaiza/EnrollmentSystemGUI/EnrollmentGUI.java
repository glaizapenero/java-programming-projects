package com.glaiza.EnrollmentSystemGUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class EnrollmentGUI extends JFrame {

    private StudentBST bst = new StudentBST();

    private JTextField txtId, txtName, txtCourse;
    private JTable table;
    private DefaultTableModel tableModel;

    public EnrollmentGUI() {
        setTitle("Enrollment System - Binary Search Tree");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Form Panel
        JPanel panelForm = new JPanel(new GridLayout(3, 2, 5, 5));
        panelForm.setBorder(
            BorderFactory.createTitledBorder("Student Details")
        );

        panelForm.add(new JLabel("Student ID:"));
        txtId = new JTextField();
        panelForm.add(txtId);

        panelForm.add(new JLabel("Student Name:"));
        txtName = new JTextField();
        panelForm.add(txtName);

        panelForm.add(new JLabel("Course:"));
        txtCourse = new JTextField();
        panelForm.add(txtCourse);

        // Buttons Panel
        JPanel panelButtons = new JPanel(new FlowLayout());

        JButton btnAdd = new JButton("Add");
        JButton btnEdit = new JButton("Edit");
        JButton btnDelete = new JButton("Delete");
        JButton btnDisplay = new JButton("Display (In-Order)");

        panelButtons.add(btnAdd);
        panelButtons.add(btnEdit);
        panelButtons.add(btnDelete);
        panelButtons.add(btnDisplay);

        // Table Setup
        tableModel = new DefaultTableModel(
            new String[]{"ID", "Name", "Course"}, 0
        );

        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        // Add Components
        add(panelForm, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(panelButtons, BorderLayout.SOUTH);

        // ADD BUTTON
        btnAdd.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txtId.getText().trim());
                String name = txtName.getText().trim();
                String course = txtCourse.getText().trim();

                if (name.isEmpty() || course.isEmpty()) {
                    JOptionPane.showMessageDialog(
                        this, "Fill all fields!"
                    );
                    return;
                }

                if (bst.search(id) != null) {
                    JOptionPane.showMessageDialog(
                        this, "Student ID already exists!"
                    );
                    return;
                }

                bst.insert(id, name, course);
                bst.populateTable(tableModel);
                clearFields();

                JOptionPane.showMessageDialog(
                    this, "Student Added Successfully!"
                );

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                    this, "Invalid ID format!"
                );
            }
        });

        // EDIT BUTTON
        btnEdit.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txtId.getText().trim());

                StudentNode node = bst.search(id);

                if (node != null) {
                    String name = txtName.getText().trim();
                    String course = txtCourse.getText().trim();

                    if (name.isEmpty() || course.isEmpty()) {
                        JOptionPane.showMessageDialog(
                            this, "Fill all fields!"
                        );
                        return;
                    }

                    node.name = name;
                    node.course = course;

                    bst.populateTable(tableModel);
                    clearFields();

                    JOptionPane.showMessageDialog(
                        this, "Student Updated Successfully!"
                    );

                } else {
                    JOptionPane.showMessageDialog(
                        this, "Student ID not found!"
                    );
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                    this, "Enter valid ID to edit!"
                );
            }
        });

        // DELETE BUTTON
        btnDelete.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txtId.getText().trim());

                if (bst.search(id) != null) {
                    bst.delete(id);
                    bst.populateTable(tableModel);
                    clearFields();

                    JOptionPane.showMessageDialog(
                        this, "Student Deleted Successfully!"
                    );

                } else {
                    JOptionPane.showMessageDialog(
                        this, "ID not found!"
                    );
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                    this, "Enter valid ID to delete!"
                );
            }
        });

        // DISPLAY BUTTON
        btnDisplay.addActionListener(e -> {
            bst.populateTable(tableModel);
        });
    }

    private void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtCourse.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new EnrollmentGUI().setVisible(true);
        });
    }
}
