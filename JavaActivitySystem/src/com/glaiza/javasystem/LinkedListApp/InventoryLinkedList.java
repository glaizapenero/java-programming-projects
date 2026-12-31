package com.glaiza.javasystem.LinkedListApp;

import javax.swing.table.DefaultTableModel;

class InventoryLinkedList {

    private Node head;

    // Add product to linked list
    public void add(Product product) {

        Node newNode = new Node(product);

        if (head == null) {
            head = newNode;
        } else {

            Node current = head;

            while (current.next != null) {
                current = current.next;
            }

            current.next = newNode;
        }
    }

    // Delete product using Product ID
    public boolean delete(String id) {

        if (head == null) {
            return false;
        }

        if (head.data.id.equals(id)) {
            head = head.next;
            return true;
        }

        Node current = head;

        while (current.next != null) {

            if (current.next.data.id.equals(id)) {
                current.next = current.next.next;
                return true;
            }

            current = current.next;
        }

        return false;
    }

    // Display linked list in JTable
    public void populateTable(DefaultTableModel model) {

        model.setRowCount(0);

        Node current = head;

        while (current != null) {

            model.addRow(new Object[]{
                current.data.id,
                current.data.name,
                current.data.quantity,
                current.data.price
            });

            current = current.next;
        }
    }
}
