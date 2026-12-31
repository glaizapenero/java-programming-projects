
package com.glaiza.javasystem.LinkedList;

import javax.swing.*;
import java.awt.*;

// Node Class
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

// Custom Linked List ADT
class CustomLinkedList {
    private Node head;
    private int 	count;
    private static final int MAX_SIZE = 10;

    public boolean isEmpty() {
        return head == null;
    }

    public boolean isFull() {
        return count == MAX_SIZE;
    }

    public int getCount() {
        return count;
    }

    // Insert at specific index
    public boolean insertAt(int index, int value) {
        if (isFull() || index < 0 || index > count) {
            return false;
        }

        Node newNode = new Node(value);

        if (index == 0) {
            newNode.next = head;
            head = newNode;
        } else {
            Node temp = head;

            for (int i = 0; i < index - 1; i++) {
                temp = temp.next;
            }

            newNode.next = temp.next;
            temp.next = newNode;
        }

        count++;
        return true;
    }

    // Delete at specific index
    public Integer deleteAt(int index) {
        if (isEmpty() || index < 0 || index >= count) {
            return null;
        }

        Node temp = head;
        int removed;

        if (index == 0) {
            removed = head.data;
            head = head.next;
        } else {
            for (int i = 0; i < index - 1; i++) {
                temp = temp.next;
            }

            removed = temp.next.data;
            temp.next = temp.next.next;
        }

        count--;
        return removed;
    }

    // Search for a value
    public int search(int key) {
        Node temp = head;
        int index = 0;

        while (temp != null) {
            if (temp.data == key) {
                return index;
            }

            temp = temp.next;
            index++;
        }

        return -1;
    }

    // Display linked list
    public String displayList() {
        if (isEmpty()) {
            return "List is Empty";
        }

        StringBuilder sb = new StringBuilder();
        Node temp = head;

        while (temp != null) {
            sb.append("[")
              .append(temp.data)
              .append("] -> ");

            temp = temp.next;
        }

        sb.append("null");
        return sb.toString();
    }
}

// Main GUI Application
public class LinkedListADT extends JFrame {

    private CustomLinkedList list = new CustomLinkedList();

    private JTextField txtValue, txtIndex;
    private JTextArea areaDisplay;

    private JLabel lblStatusEmpty, lblStatusFull, lblCount;

    public LinkedListADT() {

        setTitle("Singly Linked List GUI Manager");
        setSize(550, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Input Panel
        JPanel panelInput = new JPanel(new GridLayout(2, 4, 5, 5));
        panelInput.setBorder(
            BorderFactory.createTitledBorder("Operation Inputs")
        );

        panelInput.add(new JLabel("Value:"));

        txtValue = new JTextField();
        panelInput.add(txtValue);

        panelInput.add(new JLabel("Index (0-based):"));

        txtIndex = new JTextField();
        panelInput.add(txtIndex);

        JButton btnInsert = new JButton("Insert At Index");
        JButton btnDelete = new JButton("Delete At Index");
        JButton btnSearch = new JButton("Search Value");
        JButton btnClearInput = new JButton("Clear Fields");

        panelInput.add(btnInsert);
        panelInput.add(btnDelete);
        panelInput.add(btnSearch);
        panelInput.add(btnClearInput);

        add(panelInput, BorderLayout.NORTH);

        // Display Panel
        areaDisplay = new JTextArea();
        areaDisplay.setEditable(false);
        areaDisplay.setFont(new Font("Monospaced", Font.BOLD, 14));

        add(new JScrollPane(areaDisplay), BorderLayout.CENTER);

        // Status Panel
        JPanel panelStatus = new JPanel(new GridLayout(1, 3, 5, 5));
        panelStatus.setBorder(
            BorderFactory.createTitledBorder("List Status")
        );

        lblStatusEmpty = new JLabel("Empty: YES", SwingConstants.CENTER);
        lblStatusFull = new JLabel("Full: NO", SwingConstants.CENTER);
        lblCount = new JLabel("Count: 0", SwingConstants.CENTER);

        panelStatus.add(lblStatusEmpty);
        panelStatus.add(lblStatusFull);
        panelStatus.add(lblCount);

        add(panelStatus, BorderLayout.SOUTH);

        refreshUI("Ready.");

        // INSERT BUTTON
        btnInsert.addActionListener(e -> {
            try {
                int value = Integer.parseInt(txtValue.getText().trim());
                int index = Integer.parseInt(txtIndex.getText().trim());

                if (list.insertAt(index, value)) {
                    refreshUI("Successfully inserted " + value +
                              " at index " + index);
                } else {
                    JOptionPane.showMessageDialog(
                        this,
                        list.isFull()
                            ? "List is FULL! Maximum capacity is 10."
                            : "Invalid index. Enter an index from 0 to " +
                              list.getCount() + ".",
                        "Insertion Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid integers for Value and Index.",
                    "Input Error",
                    JOptionPane.WARNING_MESSAGE
                );
            }
        });

        // DELETE BUTTON
        btnDelete.addActionListener(e -> {
            try {
                int index = Integer.parseInt(txtIndex.getText().trim());

                Integer removed = list.deleteAt(index);

                if (removed != null) {
                    refreshUI("Successfully deleted " + removed +
                              " from index " + index);
                } else {
                    JOptionPane.showMessageDialog(
                        this,
                        "Invalid index or the list is empty.",
                        "Deletion Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid integer for Index.",
                    "Input Error",
                    JOptionPane.WARNING_MESSAGE
                );
            }
        });

        // SEARCH BUTTON
        btnSearch.addActionListener(e -> {
            try {
                int value = Integer.parseInt(txtValue.getText().trim());

                int foundIndex = list.search(value);

                if (foundIndex != -1) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Value " + value + " found at index " + foundIndex,
                        "Search Result",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                } else {
                    JOptionPane.showMessageDialog(
                        this,
                        "Value " + value + " not found.",
                        "Search Result",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid integer for Value.",
                    "Input Error",
                    JOptionPane.WARNING_MESSAGE
                );
            }
        });

        // CLEAR BUTTON
        btnClearInput.addActionListener(e -> {
            txtValue.setText("");
            txtIndex.setText("");
            txtValue.requestFocus();
        });
    }

    // Refresh GUI
    private void refreshUI(String message) {

        areaDisplay.setText(
            "=== LINKED LIST CONTENTS ===\n\n" +
            list.displayList() +
            "\n\n[Log]: " + message
        );

        lblStatusEmpty.setText(
            "Empty: " + (list.isEmpty() ? "YES" : "NO")
        );

        lblStatusFull.setText(
            "Full: " + (list.isFull() ? "YES" : "NO")
        );

        lblCount.setText(
            "Count: " + list.getCount()
        );
    }

    // Main Method
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LinkedListADT gui = new LinkedListADT();
            gui.setVisible(true);
        });
    }
}
