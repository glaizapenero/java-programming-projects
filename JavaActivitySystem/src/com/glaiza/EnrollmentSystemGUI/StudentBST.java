package com.glaiza.EnrollmentSystemGUI;

import javax.swing.table.DefaultTableModel;

public class StudentBST {
    private StudentNode root;

    public void insert(int id, String name, String course) {
        root = insertRec(root, id, name, course);
    }

    private StudentNode insertRec(StudentNode root, int id,
                                  String name, String course) {
        if (root == null) {
            return new StudentNode(id, name, course);
        }

        if (id < root.id) {
            root.left = insertRec(root.left, id, name, course);
        } else if (id > root.id) {
            root.right = insertRec(root.right, id, name, course);
        }

        return root;
    }

    public StudentNode search(int id) {
        return searchRec(root, id);
    }

    private StudentNode searchRec(StudentNode root, int id) {
        if (root == null || root.id == id) {
            return root;
        }

        if (root.id > id) {
            return searchRec(root.left, id);
        }

        return searchRec(root.right, id);
    }

    public void delete(int id) {
        root = deleteRec(root, id);
    }

    private StudentNode deleteRec(StudentNode root, int id) {
        if (root == null) {
            return null;
        }

        if (id < root.id) {
            root.left = deleteRec(root.left, id);
        } else if (id > root.id) {
            root.right = deleteRec(root.right, id);
        } else {
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            }

            StudentNode successor = minValueNode(root.right);

            root.id = successor.id;
            root.name = successor.name;
            root.course = successor.course;

            root.right = deleteRec(root.right, successor.id);
        }

        return root;
    }

    private StudentNode minValueNode(StudentNode node) {
        StudentNode current = node;

        while (current.left != null) {
            current = current.left;
        }

        return current;
    }

    public void populateTable(DefaultTableModel model) {
        model.setRowCount(0);
        inorderRec(root, model);
    }

    private void inorderRec(StudentNode root,
                            DefaultTableModel model) {
        if (root != null) {
            inorderRec(root.left, model);

            model.addRow(new Object[]{
                root.id, root.name, root.course
            });

            inorderRec(root.right, model);
        }
    }
}
