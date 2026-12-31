
package com.glaiza.javasystem.bankqueue;

import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.LinkedList;
import java.util.Queue;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class BankQueueGUI extends JFrame implements ActionListener {

    // Bank Queue State
    private Queue<BankCustomer> bankQueue;
    private int ticketCounter = 1001;

    // GUI Components
    private JComboBox<String> transactionBox;
    private JTextField displayField, statusField;
    private JButton btnIssue, btnServe, btnPeek, btnDisplay, btnExit;

    public BankQueueGUI() {

        bankQueue = new LinkedList<>();

        // Frame Setup
        setTitle("Bank Queue Management System");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 1, 5, 5));
        setLocationRelativeTo(null);

        // Transaction Selection Panel
        JPanel inputPanel = new JPanel(new FlowLayout());

        inputPanel.add(new JLabel("Select Service Type:"));

        String[] services = {
            "Deposit",
            "Withdrawal",
            "Loan Services",
            "Account Inquiry"
        };

        transactionBox = new JComboBox<>(services);
        inputPanel.add(transactionBox);

        add(inputPanel);

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout());

        btnIssue = new JButton("1. Issue Ticket");
        btnServe = new JButton("2. Serve Next");
        btnPeek = new JButton("3. Peek Next");
        btnDisplay = new JButton("4. View Queue");
        btnExit = new JButton("5. Exit System");

        buttonPanel.add(btnIssue);
        buttonPanel.add(btnServe);
        buttonPanel.add(btnPeek);
        buttonPanel.add(btnDisplay);
        buttonPanel.add(btnExit);

        add(buttonPanel);

        // Register Action Listeners
        btnIssue.addActionListener(this);
        btnServe.addActionListener(this);
        btnPeek.addActionListener(this);
        btnDisplay.addActionListener(this);
        btnExit.addActionListener(this);

        // Status Message Fields
        statusField = new JTextField(
            "Status: Bank Queue System is open."
        );

        statusField.setEditable(false);
        add(statusField);

        // Queue Display Field
        displayField = new JTextField(
            "Active Waiting Line Displays Here"
        );

        displayField.setEditable(false);
        displayField.setFont(
            new Font("Monospaced", Font.BOLD, 12)
        );

        add(displayField);
    }

    // Maps UI events directly to a switch structure
    @Override
    public void actionPerformed(ActionEvent e) {

        Object source = e.getSource();
        int switchChoice = 0;

        if (source == btnIssue)
            switchChoice = 1;
        else if (source == btnServe)
            switchChoice = 2;
        else if (source == btnPeek)
            switchChoice = 3;
        else if (source == btnDisplay)
            switchChoice = 4;
        else if (source == btnExit)
            switchChoice = 5;

        // Functional switch application execution
        switch (switchChoice) {

            case 1:
                // Issue Ticket (Enqueue)
                String service =
                    (String) transactionBox.getSelectedItem();

                BankCustomer newCustomer =
                    new BankCustomer(ticketCounter++, service);

                bankQueue.add(newCustomer);

                statusField.setText("Issued: " + newCustomer);

                updateQueueDisplay();
                break;

            case 2:
                // Serve Next (Dequeue)
                if (!bankQueue.isEmpty()) {

                    BankCustomer served = bankQueue.poll();

                    statusField.setText("Now Serving: " + served);

                    updateQueueDisplay();

                } else {

                    statusField.setText(
                        "Status: No customers waiting in line."
                    );

                    displayField.setText("Queue is empty!");
                }
                break;

            case 3:
                // Peek Next Customer
                if (!bankQueue.isEmpty()) {

                    BankCustomer nextUp = bankQueue.peek();

                    statusField.setText(
                        "Next in Line: Ticket #"
                        + nextUp.getTicketNumber()
                        + " for "
                        + nextUp.getTransactionType()
                    );

                } else {

                    statusField.setText(
                        "Status: Queue is completely empty."
                    );
                }
                break;

            case 4:
                // View Entire Queue
                updateQueueDisplay();

                statusField.setText(
                    "Status: Current queue snapshot refreshed."
                );
                break;

            case 5:
                // Exit Bank App
                int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Close Bank Queue System?",
                    "Exit",
                    JOptionPane.YES_NO_OPTION
                );

                if (confirm == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
                break;

            default:
                statusField.setText(
                    "Status: Invalid System Option."
                );
        }
    }

    // Helper utility to show real-time line conditions
    private void updateQueueDisplay() {

        if (bankQueue.isEmpty()) {

            displayField.setText("Waiting Line: [ Empty ]");
            return;
        }

        StringBuilder sb = new StringBuilder("Front -> ");

        for (BankCustomer customer : bankQueue) {

            sb.append(customer.toString()).append(" ");
        }

        sb.append("<- Rear");

        displayField.setText(sb.toString());
    }

    // Main Method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new BankQueueGUI().setVisible(true);
        });
    }
}
