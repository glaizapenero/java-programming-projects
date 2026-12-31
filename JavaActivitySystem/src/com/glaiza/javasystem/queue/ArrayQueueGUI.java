
package com.glaiza.javasystem.queue;

import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class ArrayQueueGUI extends JFrame implements ActionListener {

    private QueueAppGUI queue;

    private JTextField inputField;
    private JTextField displayField;
    private JTextField statusField;

    private JButton btnEnqueue;
    private JButton btnDequeue;
    private JButton btnPeek;
    private JButton btnDisplay;
    private JButton btnExit;

    public ArrayQueueGUI() {

        // Initialize queue with a fixed size of 5
        queue = new QueueAppGUI(5);

        // Frame setup
        setTitle("Queue GUI Application");
        setSize(550, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 1, 5, 5));
        setLocationRelativeTo(null);

        // Input Panel
        JPanel inputPanel = new JPanel(new FlowLayout());

        inputPanel.add(new JLabel("Enter Value:"));

        inputField = new JTextField(10);
        inputPanel.add(inputField);

        add(inputPanel);

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout());

        btnEnqueue = new JButton("1. Enqueue");
        btnDequeue = new JButton("2. Dequeue");
        btnPeek = new JButton("3. Peek");
        btnDisplay = new JButton("4. Display");
        btnExit = new JButton("5. Exit");

        buttonPanel.add(btnEnqueue);
        buttonPanel.add(btnDequeue);
        buttonPanel.add(btnPeek);
        buttonPanel.add(btnDisplay);
        buttonPanel.add(btnExit);

        add(buttonPanel);

        // Action Listeners
        btnEnqueue.addActionListener(this);
        btnDequeue.addActionListener(this);
        btnPeek.addActionListener(this);
        btnDisplay.addActionListener(this);
        btnExit.addActionListener(this);

        // Status Field
        statusField = new JTextField(
            "Status: App Started. Queue Size: 5"
        );
        statusField.setEditable(false);
        add(statusField);

        // Display Field
        displayField = new JTextField("Queue Visualizer");
        displayField.setEditable(false);
        displayField.setFont(
            new Font("Monospaced", Font.BOLD, 14)
        );
        add(displayField);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        Object source = e.getSource();

        if (source == btnEnqueue) {

            // ENQUEUE
            try {

                int val = Integer.parseInt(
                    inputField.getText().trim()
                );

                if (queue.enqueue(val)) {

                    statusField.setText(
                        "Status: Inserted " + val
                    );

                } else {

                    statusField.setText(
                        "Status: Error! Queue is Full."
                    );
                }

                displayField.setText(queue.displayString());

            } catch (NumberFormatException ex) {

                statusField.setText(
                    "Status: Please enter a valid integer."
                );

            }

            inputField.setText("");

        } else if (source == btnDequeue) {

            // DEQUEUE
            if (queue.isEmpty()) {

                statusField.setText(
                    "Status: Error! Queue is Empty."
                );

            } else {

                int deleted = queue.dequeue();

                statusField.setText(
                    "Status: Removed " + deleted
                );
            }

            displayField.setText(queue.displayString());

        } else if (source == btnPeek) {

            // PEEK
            if (queue.isEmpty()) {

                statusField.setText(
                    "Status: Queue is Empty."
                );

            } else {

                int frontVal = queue.peek();

                statusField.setText(
                    "Status: Front element is " + frontVal
                );
            }

        } else if (source == btnDisplay) {

            // DISPLAY
            displayField.setText(queue.displayString());

            statusField.setText(
                "Status: Displaying current elements."
            );

        } else if (source == btnExit) {

            // EXIT
            System.exit(0);

        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new ArrayQueueGUI().setVisible(true);

        });
    }
}
