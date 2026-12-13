package com.kiruba.jobportal;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

/** Main Swing screen: search vacancies, add a vacancy and submit an application. */
public class JobPortalFrame extends JFrame {
    private final JobDAO jobDAO = new JobDAO();
    private final JTextField searchField = new JTextField(22);
    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"ID", "Job Title", "Company", "Location", "Type"}, 0) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private final JTable jobTable = new JTable(tableModel);

    public JobPortalFrame() {
        super("Java Job Portal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 520);
        setLocationRelativeTo(null);
        buildInterface();
        loadJobs("");
    }

    private void buildInterface() {
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Search jobs:"));
        top.add(searchField);

        JButton searchButton = new JButton("Search");
        searchButton.addActionListener(event -> loadJobs(searchField.getText()));
        JButton showAllButton = new JButton("Show All");
        showAllButton.addActionListener(event -> {
            searchField.setText("");
            loadJobs("");
        });
        top.add(searchButton);
        top.add(showAllButton);

        jobTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        jobTable.setRowHeight(25);

        JButton applyButton = new JButton("Apply for Selected Job");
        applyButton.addActionListener(event -> applyForSelectedJob());
        JButton addJobButton = new JButton("Add Job Vacancy");
        addJobButton.addActionListener(event -> addJob());

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.add(addJobButton);
        bottom.add(applyButton);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(jobTable), BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);
    }

    private void loadJobs(String keyword) {
        try {
            tableModel.setRowCount(0);
            List<Job> jobs = jobDAO.findJobs(keyword);
            for (Job job : jobs) {
                tableModel.addRow(new Object[]{
                        job.getId(), job.getTitle(), job.getCompany(),
                        job.getLocation(), job.getJobType()
                });
            }
        } catch (SQLException exception) {
            showDatabaseError(exception);
        }
    }

    private void addJob() {
        JTextField title = new JTextField();
        JTextField company = new JTextField();
        JTextField location = new JTextField();
        JComboBox<String> type = new JComboBox<>(new String[]{"Full-time", "Internship", "Part-time", "Contract"});
        JTextArea description = new JTextArea(4, 22);
        Object[] fields = {
                "Job title:", title,
                "Company:", company,
                "Location:", location,
                "Job type:", type,
                "Description:", new JScrollPane(description)
        };

        int choice = JOptionPane.showConfirmDialog(this, fields, "Add Job Vacancy",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (choice != JOptionPane.OK_OPTION) return;

        if (title.getText().isBlank() || company.getText().isBlank()
                || location.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "Title, company and location are required.");
            return;
        }

        try {
            jobDAO.addJob(title.getText().trim(), company.getText().trim(),
                    location.getText().trim(), (String) type.getSelectedItem(),
                    description.getText().trim());
            JOptionPane.showMessageDialog(this, "Job vacancy added successfully.");
            loadJobs("");
        } catch (SQLException exception) {
            showDatabaseError(exception);
        }
    }

    private void applyForSelectedJob() {
        int selectedRow = jobTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select a job first.");
            return;
        }

        int jobId = (int) tableModel.getValueAt(selectedRow, 0);
        JTextField name = new JTextField();
        JTextField email = new JTextField();
        Object[] fields = {"Your name:", name, "Email address:", email};

        int choice = JOptionPane.showConfirmDialog(this, fields, "Apply for Job",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (choice != JOptionPane.OK_OPTION) return;

        if (name.getText().isBlank() || !email.getText().contains("@")) {
            JOptionPane.showMessageDialog(this, "Enter your name and a valid email address.");
            return;
        }

        try {
            jobDAO.applyForJob(jobId, name.getText().trim(), email.getText().trim());
            JOptionPane.showMessageDialog(this, "Application submitted successfully.");
        } catch (SQLException exception) {
            showDatabaseError(exception);
        }
    }

    private void showDatabaseError(SQLException exception) {
        JOptionPane.showMessageDialog(this,
                "Could not access the database. Check MySQL is running, the database is created, " +
                "and DBConnection.java has the correct password.\n\nDetails: " + exception.getMessage(),
                "Database Error", JOptionPane.ERROR_MESSAGE);
    }
}
