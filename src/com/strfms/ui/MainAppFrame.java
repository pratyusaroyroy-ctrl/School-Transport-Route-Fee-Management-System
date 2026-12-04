package com.strfms.ui;

import com.strfms.exception.TransportException;
import com.strfms.model.BusRoute;
import com.strfms.model.FeeTransaction;
import com.strfms.model.Student;
import com.strfms.service.TransportManager;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Arrays;
import java.util.List;

public class MainAppFrame extends JFrame {
    private TransportManager manager;
    private DefaultTableModel routeTableModel, studentTableModel, feeTableModel;
    private JComboBox<String> routeCombo, stopCombo, feeStudentCombo;

    public MainAppFrame() {
        manager = new TransportManager();
        setTitle("School Transport Route and Fee Management System");
        setSize(960, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("SansSerif", Font.BOLD, 13));
        tabs.addTab("Bus Routes", createRoutePanel());
        tabs.addTab("Student Allocation", createStudentPanel());
        tabs.addTab("Fee Collection", createFeePanel());

        add(tabs);
        refreshAllTables();
    }

    private JPanel createRoutePanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel form = new JPanel(new GridLayout(4, 4, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Add New Bus Route"));

        JTextField txtId = new JTextField();
        JTextField txtName = new JTextField();
        JTextField txtBus = new JTextField();
        JTextField txtDriver = new JTextField();
        JTextField txtCap = new JTextField();
        JTextField txtFee = new JTextField();
        JTextField txtStops = new JTextField();
        JButton btnAdd = new JButton("Save Route");

        form.add(new JLabel("Route ID:")); form.add(txtId);
        form.add(new JLabel("Route Name:")); form.add(txtName);
        form.add(new JLabel("Bus Number:")); form.add(txtBus);
        form.add(new JLabel("Driver Name:")); form.add(txtDriver);
        form.add(new JLabel("Seat Capacity:")); form.add(txtCap);
        form.add(new JLabel("Monthly Fee (Rs):")); form.add(txtFee);
        form.add(new JLabel("Stops (comma separated):")); form.add(txtStops);
        form.add(new JLabel("")); form.add(btnAdd);

        routeTableModel = new DefaultTableModel(new String[]{"Route ID", "Route Name", "Bus No", "Driver", "Capacity", "Occupied", "Vacant", "Monthly Fee", "Stops"}, 0);
        JTable table = new JTable(routeTableModel);

        btnAdd.addActionListener(e -> {
            try {
                int cap = Integer.parseInt(txtCap.getText().trim());
                double fee = Double.parseDouble(txtFee.getText().trim());
                List<String> stops = Arrays.asList(txtStops.getText().split(","));
                manager.addRoute(txtId.getText().trim(), txtName.getText().trim(), txtBus.getText().trim(),
                        txtDriver.getText().trim(), cap, fee, stops);
                JOptionPane.showMessageDialog(this, "Bus route added successfully.");
                txtId.setText(""); txtName.setText(""); txtBus.setText("");
                txtDriver.setText(""); txtCap.setText(""); txtFee.setText(""); txtStops.setText("");
                refreshAllTables();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter valid numeric values for capacity and fee.", "Input Error", JOptionPane.ERROR_MESSAGE);
            } catch (TransportException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Validation Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createStudentPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel form = new JPanel(new GridLayout(5, 4, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Assign Student to Transport Route"));

        JTextField txtId = new JTextField();
        JTextField txtName = new JTextField();
        JTextField txtPhone = new JTextField();
        JTextField txtGrade = new JTextField();
        routeCombo = new JComboBox<>();
        stopCombo = new JComboBox<>();
        JTextField txtMonths = new JTextField("3");
        JTextField txtDiscount = new JTextField("0");
        JButton btnAssign = new JButton("Assign Student");
        JButton btnDelete = new JButton("Remove Selected");

        routeCombo.addActionListener(e -> updateStopDropdown());

        form.add(new JLabel("Student ID:")); form.add(txtId);
        form.add(new JLabel("Student Name:")); form.add(txtName);
        form.add(new JLabel("Parent Phone (10 digits):")); form.add(txtPhone);
        form.add(new JLabel("Class / Section:")); form.add(txtGrade);
        form.add(new JLabel("Select Route:")); form.add(routeCombo);
        form.add(new JLabel("Pickup Stop:")); form.add(stopCombo);
        form.add(new JLabel("Billing Months:")); form.add(txtMonths);
        form.add(new JLabel("Discount (%):")); form.add(txtDiscount);
        form.add(btnDelete); form.add(new JLabel(""));
        form.add(new JLabel("")); form.add(btnAssign);

        studentTableModel = new DefaultTableModel(new String[]{"Student ID", "Name", "Class", "Phone", "Route", "Stop", "Total Fee", "Paid", "Due"}, 0);
        JTable table = new JTable(studentTableModel);

        btnAssign.addActionListener(e -> {
            try {
                String selectedRoute = (String) routeCombo.getSelectedItem();
                String routeId = selectedRoute != null ? selectedRoute.split(":")[0] : "";
                String stop = (String) stopCombo.getSelectedItem();
                int months = Integer.parseInt(txtMonths.getText().trim());
                double disc = Double.parseDouble(txtDiscount.getText().trim());

                manager.registerStudent(txtId.getText().trim(), txtName.getText().trim(),
                        txtPhone.getText().trim(), txtGrade.getText().trim(), routeId, stop, months, disc);
                JOptionPane.showMessageDialog(this, "Student assigned to route.");
                txtId.setText(""); txtName.setText(""); txtPhone.setText(""); txtGrade.setText("");
                refreshAllTables();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Months and Discount must be valid numbers.", "Input Error", JOptionPane.ERROR_MESSAGE);
            } catch (TransportException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Allocation Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select a student row first.");
                return;
            }
            String stId = (String) studentTableModel.getValueAt(row, 0);
            try {
                manager.removeStudent(stId);
                refreshAllTables();
            } catch (TransportException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createFeePanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel form = new JPanel(new GridLayout(2, 4, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Collect Transport Fee"));

        feeStudentCombo = new JComboBox<>();
        JTextField txtAmount = new JTextField();
        JComboBox<String> modeCombo = new JComboBox<>(new String[]{"Cash", "UPI", "Bank Transfer", "Cheque"});
        JButton btnPay = new JButton("Record Payment");

        form.add(new JLabel("Select Student:")); form.add(feeStudentCombo);
        form.add(new JLabel("Amount (Rs):")); form.add(txtAmount);
        form.add(new JLabel("Payment Mode:")); form.add(modeCombo);
        form.add(new JLabel("")); form.add(btnPay);

        feeTableModel = new DefaultTableModel(new String[]{"Receipt ID", "Student ID", "Amount Paid (Rs)", "Payment Mode", "Date"}, 0);
        JTable table = new JTable(feeTableModel);

        btnPay.addActionListener(e -> {
            try {
                String sel = (String) feeStudentCombo.getSelectedItem();
                if (sel == null) throw new TransportException("No student available.");
                String stId = sel.split(" - ")[0];
                double amt = Double.parseDouble(txtAmount.getText().trim());
                FeeTransaction tx = manager.recordPayment(stId, amt, (String) modeCombo.getSelectedItem());
                JOptionPane.showMessageDialog(this, "Payment recorded. Receipt ID: " + tx.getReceiptId());
                txtAmount.setText("");
                refreshAllTables();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter a valid numeric amount.", "Input Error", JOptionPane.ERROR_MESSAGE);
            } catch (TransportException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Payment Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    private void updateStopDropdown() {
        stopCombo.removeAllItems();
        String selected = (String) routeCombo.getSelectedItem();
        if (selected == null) return;
        String routeId = selected.split(":")[0];
        for (BusRoute r : manager.getAllRoutes()) {
            if (r.getRouteId().equals(routeId)) {
                for (String stop : r.getStops()) {
                    stopCombo.addItem(stop.trim());
                }
            }
        }
    }

    private void refreshAllTables() {
        routeTableModel.setRowCount(0);
        routeCombo.removeAllItems();
        for (BusRoute r : manager.getAllRoutes()) {
            routeTableModel.addRow(new Object[]{
                r.getRouteId(), r.getRouteName(), r.getBusNumber(), r.getDriverName(),
                r.getCapacity(), r.getOccupiedSeats(), r.getAvailableSeats(),
                r.getBaseMonthlyFee(), String.join(", ", r.getStops())
            });
            routeCombo.addItem(r.toString());
        }

        studentTableModel.setRowCount(0);
        feeStudentCombo.removeAllItems();
        for (Student s : manager.getAllStudents()) {
            studentTableModel.addRow(new Object[]{
                s.getId(), s.getName(), s.getGrade(), s.getContactNo(),
                s.getRouteId(), s.getStopName(), s.getTotalFee(), s.getPaidFee(), s.getDueFee()
            });
            feeStudentCombo.addItem(s.getId() + " - " + s.getName() + " (Due: Rs." + s.getDueFee() + ")");
        }

        feeTableModel.setRowCount(0);
        for (FeeTransaction tx : manager.getAllTransactions()) {
            feeTableModel.addRow(new Object[]{
                tx.getReceiptId(), tx.getStudentId(), tx.getAmountPaid(), tx.getPaymentMode(), tx.getPaymentDate()
            });
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainAppFrame().setVisible(true));
    }
}