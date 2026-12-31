
package com.glaiza.javasystem.stack;

import javax.swing.*;
import java.awt.*;

public class StackLibraryGUI extends JFrame {

    private BookStack returnPile;
    private JTextField txtIsbn, txtTitle, txtAuthor;
    private DefaultListModel<String> listModel;
    private JLabel lblStatus;

    public StackLibraryGUI() {
        returnPile = new BookStack();
        initializeUI();			
    }

    private void initializeUI() {
        setTitle("Library Return Management System");
        setSize(750, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel header = new JLabel(
                "Book Return Desk Tracker (LIFO Stack)",
        	        JLabel.CENTER
        );
        header.setFont(new Font("Arial", Font.BOLD, 18));
        add(header, BorderLayout.NORTH);

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(
                BorderFactory.createTitledBorder("Manage Returns")
        );
        leftPanel.setPreferredSize(new Dimension(320, 350));

        JPanel form = new JPanel(new GridLayout(3, 2, 5, 10));

        form.add(new JLabel("Title:"));
        txtTitle = new JTextField();
        form.add(txtTitle);

        form.add(new JLabel("Author:"));
        txtAuthor = new JTextField();
        form.add(txtAuthor);

        form.add(new JLabel("ISBN:"));
        txtIsbn = new JTextField();
        form.add(txtIsbn);

        leftPanel.add(form);
        leftPanel.add(Box.createRigidArea(new Dimension(0, 15)));

        JButton btnPush = new JButton("Push Book (Add to Pile)");
        JButton btnPop = new JButton("Pop Book (Process & Shelve)");
        JButton btnPeek = new JButton("Peek Book (Check Top)");

        btnPush.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnPop.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnPeek.setAlignmentX(Component.CENTER_ALIGNMENT);

        leftPanel.add(btnPush);
        leftPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        leftPanel.add(btnPop);
        leftPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        leftPanel.add(btnPeek);

        add(leftPanel, BorderLayout.WEST);

        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBorder(BorderFactory.createTitledBorder(
                "Current Return Desk Pile (Top First)"
        ));

        listModel = new DefaultListModel<>();
        JList<String> visualList = new JList<>(listModel);
        visualList.setFont(new Font("Monospaced", Font.PLAIN, 12));

        rightPanel.add(new JScrollPane(visualList), BorderLayout.CENTER);
        add(rightPanel, BorderLayout.CENTER);

        lblStatus = new JLabel("System Ready.");
        lblStatus.setBorder(
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        );
        lblStatus.setForeground(Color.BLUE);
        add(lblStatus, BorderLayout.SOUTH);

        // PUSH: Add a book to the top of the stack.
        btnPush.addActionListener(e -> {
            String title = txtTitle.getText().trim();
            String author = txtAuthor.getText().trim();
            String isbn = txtIsbn.getText().trim();

            if (title.isEmpty() || author.isEmpty() || isbn.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please fill in all book details.",
                        "Input Error",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            Book newBook = new Book(isbn, title, author);
            returnPile.push(newBook);

            txtTitle.setText("");
            txtAuthor.setText("");
            txtIsbn.setText("");

            updateVisualStack();
            lblStatus.setText("Added: " + newBook.getTitle());
        });

        // POP: Remove the book at the top.
        btnPop.addActionListener(e -> {
            Book processed = returnPile.pop();

            if (processed == null) {
                JOptionPane.showMessageDialog(
                        this,
                        "There are no books to process.",
                        "Stack Empty",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            updateVisualStack();
            lblStatus.setText(
                    "Shelved and removed: " + processed.getTitle()
            );
        });

        // PEEK: Display the top book without removing it.
        btnPeek.addActionListener(e -> {
            Book topBook = returnPile.peek();

            if (topBook == null) {
                lblStatus.setText("The pile is currently empty.");
                JOptionPane.showMessageDialog(
                        this,
                        "The return stack is empty.",
                        "Stack Peek",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                lblStatus.setText("Inspecting top item.");
                JOptionPane.showMessageDialog(
                        this,
                        "Next up for shelving:\n" + topBook,
                        "Peek Top Book",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        // Sample books.
        returnPile.push(new Book(
                "978-0134685991", "Effective Java", "Joshua Bloch"
        ));
        returnPile.push(new Book(
                "978-0132350884", "Clean Code", "Robert C. Martin"
        ));

        updateVisualStack();
    }

    private void updateVisualStack() {
        listModel.clear();

        for (String item : returnPile.toArrayStrings()) {
            listModel.addElement(item);
        }

        if (returnPile.isEmpty()) {
            lblStatus.setText("Pile is empty. All books re-shelved.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new StackLibraryGUI().setVisible(true);
        });
    }
}
