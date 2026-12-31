
package com.glaiza.javasystem.clinicscheduler;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.FlowLayout;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashSet;
import java.util.Set;

public class ClinicScheduler extends JFrame {

    // --- GRAPH DATA STRUCTURE USING HASHMAP ---
    private HashMap<String, List<String>> graph =
            new HashMap<>();

    // --- GUI COMPONENTS ---
    private JTextField entityNameField;
    private JComboBox<String> entityTypeBox;
    private JButton addEntityBtn;
    private JButton deleteEntityBtn;

    private JList<String> entitiesList;
    private DefaultListModel<String> entitiesListModel;

    private JComboBox<String> sourceCombo;
    private JComboBox<String> targetCombo;
    private JTextField appointmentTimeField;

    private JButton addEdgeBtn;
    private JButton editEdgeBtn;
    private JButton deleteEdgeBtn;

    private JTable appointmentsTable;
    private DefaultTableModel appointmentsTableModel;

    // --- CONSTRUCTOR ---
    public ClinicScheduler() {

        setTitle("Clinic Scheduler - Graph and HashMap");
        setSize(850, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- ENTITY INPUT PANEL ---
        JPanel entityPanel = new JPanel(new GridLayout(2, 4, 5, 5));
        entityPanel.setBorder(
                BorderFactory.createTitledBorder("Manage Doctors and Patients"));

        entityNameField = new JTextField();

        entityTypeBox = new JComboBox<>(
                new String[]{"Doctor", "Patient"});

        addEntityBtn = new JButton("Add Entity");
        deleteEntityBtn = new JButton("Delete Entity");

        entityPanel.add(new JLabel("Entity Name:"));
        entityPanel.add(entityNameField);
        entityPanel.add(new JLabel("Entity Type:"));
        entityPanel.add(entityTypeBox);

        entityPanel.add(addEntityBtn);
        entityPanel.add(deleteEntityBtn);
        entityPanel.add(new JLabel(""));
        entityPanel.add(new JLabel(""));

        add(entityPanel, BorderLayout.NORTH);

        // --- ENTITIES LIST ---
        entitiesListModel = new DefaultListModel<>();
        entitiesList = new JList<>(entitiesListModel);

        JScrollPane listScroll = new JScrollPane(entitiesList);
        listScroll.setBorder(
                BorderFactory.createTitledBorder("Entities List"));

        // --- APPOINTMENTS TABLE ---
        appointmentsTableModel = new DefaultTableModel(
                new String[]{"Doctor / Source",
                        "Patient / Target",
                        "Appointment Schedule"}, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        appointmentsTable = new JTable(appointmentsTableModel);

        JScrollPane tableScroll =
                new JScrollPane(appointmentsTable);

        tableScroll.setBorder(
                BorderFactory.createTitledBorder("Appointments Table"));

        // --- CENTER PANEL ---
        JSplitPane centerPanel = new JSplitPane(
                JSplitPane.HORIZONTAL_SPLIT,
                listScroll,
                tableScroll);

        centerPanel.setDividerLocation(250);

        add(centerPanel, BorderLayout.CENTER);

        // --- APPOINTMENT INPUT PANEL ---
        JPanel appointmentPanel = new JPanel(
                new GridLayout(2, 4, 5, 5));

        appointmentPanel.setBorder(
                BorderFactory.createTitledBorder("Manage Appointments"));

        sourceCombo = new JComboBox<>();
        targetCombo = new JComboBox<>();

        appointmentTimeField = new JTextField();

        addEdgeBtn = new JButton("Add Edge");
        editEdgeBtn = new JButton("Edit Edge");
        deleteEdgeBtn = new JButton("Delete Edge");

        appointmentPanel.add(new JLabel("Source:"));
        appointmentPanel.add(sourceCombo);

        appointmentPanel.add(new JLabel("Target:"));
        appointmentPanel.add(targetCombo);

        appointmentPanel.add(new JLabel("Appointment Time / Room:"));
        appointmentPanel.add(appointmentTimeField);

        appointmentPanel.add(addEdgeBtn);
        appointmentPanel.add(editEdgeBtn);

        JPanel bottomPanel = new JPanel(new BorderLayout());

        JPanel buttonsPanel = new JPanel(new FlowLayout());
        buttonsPanel.add(deleteEdgeBtn);

        bottomPanel.add(appointmentPanel, BorderLayout.CENTER);
        bottomPanel.add(buttonsPanel, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);

        // --- EVENT LISTENERS (CRUD OPERATIONS) ---

        // 1. CREATE VERTEX: ADD DOCTOR OR PATIENT
        addEntityBtn.addActionListener(e -> {

            String name = entityNameField.getText().trim();

            String type = (String) entityTypeBox.getSelectedItem();

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please enter a name.");
                return;
            }

            String vertexKey = name + " (" + type + ")";

            if (graph.containsKey(vertexKey)) {
                JOptionPane.showMessageDialog(this,
                        "Entity already exists!");
                return;
            }

            // Add to Graph structure
            graph.put(vertexKey, new ArrayList<>());

            // Update UI
            entitiesListModel.addElement(vertexKey);
            sourceCombo.addItem(vertexKey);
            targetCombo.addItem(vertexKey);

            entityNameField.setText("");
        });

        // 2. DELETE VERTEX: REMOVE DOCTOR OR PATIENT
        addEntityBtn.setToolTipText("Add a doctor or patient");

        deleteEntityBtn.addActionListener(e -> {

            String selected = entitiesList.getSelectedValue();

            if (selected == null) {
                JOptionPane.showMessageDialog(this,
                        "Select an entity from the list to delete.");
                return;
            }

            // Remove vertex from graph
            graph.remove(selected);

            // Remove all connections to the selected vertex
            for (List<String> neighbors : graph.values()) {

                neighbors.removeIf(edge ->
                        edge.startsWith(selected + " ["));
            }

            // Synchronize UI components
            entitiesListModel.removeElement(selected);

            sourceCombo.removeItem(selected);
            targetCombo.removeItem(selected);

            refreshAppointmentsTable();
        });

        // 3. CREATE EDGE: CONNECT DOCTOR AND PATIENT
        addEdgeBtn.addActionListener(e -> {

            String p1 = (String) sourceCombo.getSelectedItem();
            String p2 = (String) targetCombo.getSelectedItem();

            String details =
                    appointmentTimeField.getText().trim();

            if (p1 == null || p2 == null || p1.equals(p2)) {

                JOptionPane.showMessageDialog(this,
                        "Select two different valid entities.");
                return;
            }

            if (details.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Please enter schedule details (e.g., Time/Room).");
                return;
            }

            // Create undirected graph edge representation
            graph.get(p1).add(p2 + " [" + details + "]");
            graph.get(p2).add(p1 + " [" + details + "]");

            refreshAppointmentsTable();

            appointmentTimeField.setText("");
        });

        // 4. UPDATE EDGE: EDIT APPOINTMENT DETAILS
        editEdgeBtn.addActionListener(e -> {

            int selectedRow =
                    appointmentsTable.getSelectedRow();

            if (selectedRow == -1) {

                JOptionPane.showMessageDialog(this,
                        "Select an appointment from the table to edit.");
                return;
            }

            String p1 = (String)
                    appointmentsTableModel.getValueAt(selectedRow, 0);

            String p2 = (String)
                    appointmentsTableModel.getValueAt(selectedRow, 1);

            String oldDetails = (String)
                    appointmentsTableModel.getValueAt(selectedRow, 2);

            String newDetails = JOptionPane.showInputDialog(
                    this,
                    "Edit schedule details:",
                    oldDetails);

            if (newDetails == null || newDetails.trim().isEmpty()) {
                return;
            }

            // Remove old graph edge relationships
            graph.get(p1).remove(p2 + " [" + oldDetails + "]");
            graph.get(p2).remove(p1 + " [" + oldDetails + "]");

            // Insert updated edge data
            graph.get(p1).add(
                    p2 + " [" + newDetails.trim() + "]");

            graph.get(p2).add(
                    p1 + " [" + newDetails.trim() + "]");

            refreshAppointmentsTable();
        });

        // 5. DELETE EDGE: CANCEL APPOINTMENT
        deleteEdgeBtn.addActionListener(e -> {

            int selectedRow =
                    appointmentsTable.getSelectedRow();

            if (selectedRow == -1) {

                JOptionPane.showMessageDialog(this,
                        "Select an appointment from the table to cancel.");
                return;
            }

            String p1 = (String)
                    appointmentsTableModel.getValueAt(selectedRow, 0);

            String p2 = (String)
                    appointmentsTableModel.getValueAt(selectedRow, 1);

            String details = (String)
                    appointmentsTableModel.getValueAt(selectedRow, 2);

            // Remove graph connections
            graph.get(p1).remove(p2 + " [" + details + "]");
            graph.get(p2).remove(p1 + " [" + details + "]");

            refreshAppointmentsTable();
        });

    }

    // --- REFRESH APPOINTMENTS TABLE ---
    private void refreshAppointmentsTable() {

        appointmentsTableModel.setRowCount(0);

        Set<String> renderedEdges = new HashSet<>();

        for (Map.Entry<String, List<String>> entry
                : graph.entrySet()) {

            String nodeA = entry.getKey();

            for (String connection : entry.getValue()) {

                // Parse target node and schedule
                int splitIndex = connection.indexOf(" [");

                if (splitIndex == -1) {
                    continue;
                }

                String nodeB =
                        connection.substring(0, splitIndex);

                String details =
                        connection.substring(
                                splitIndex + 2,
                                connection.length() - 1);

                // Prevent duplicate display of undirected edges
                String uniqueEdgeId =
                        nodeA.compareTo(nodeB) < 0
                        ? nodeA + "||" + nodeB + "||" + details
                        : nodeB + "||" + nodeA + "||" + details;

                if (!renderedEdges.contains(uniqueEdgeId)) {

                    renderedEdges.add(uniqueEdgeId);

                    appointmentsTableModel.addRow(
                            new Object[]{
                                    nodeA,
                                    nodeB,
                                    details
                            });
                }
            }
        }
    }

    // --- MAIN METHOD ---
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new ClinicScheduler().setVisible(true));
    }
}
