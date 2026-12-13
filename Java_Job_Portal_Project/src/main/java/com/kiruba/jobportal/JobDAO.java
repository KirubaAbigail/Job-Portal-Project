package com.kiruba.jobportal;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/** Database operations for jobs and applications. */
public class JobDAO {
    public List<Job> findJobs(String keyword) throws SQLException {
        String sql = "SELECT id, title, company, location, job_type, description " +
                     "FROM jobs WHERE title LIKE ? OR company LIKE ? OR location LIKE ? ORDER BY id DESC";
        List<Job> jobs = new ArrayList<>();
        String search = "%" + keyword.trim() + "%";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, search);
            statement.setString(2, search);
            statement.setString(3, search);

            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    jobs.add(new Job(
                            result.getInt("id"),
                            result.getString("title"),
                            result.getString("company"),
                            result.getString("location"),
                            result.getString("job_type"),
                            result.getString("description")
                    ));
                }
            }
        }
        return jobs;
    }

    public void addJob(String title, String company, String location,
                       String jobType, String description) throws SQLException {
        String sql = "INSERT INTO jobs(title, company, location, job_type, description) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, title);
            statement.setString(2, company);
            statement.setString(3, location);
            statement.setString(4, jobType);
            statement.setString(5, description);
            statement.executeUpdate();
        }
    }

    public void applyForJob(int jobId, String applicantName, String email) throws SQLException {
        String sql = "INSERT INTO applications(job_id, applicant_name, email) VALUES (?, ?, ?)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, jobId);
            statement.setString(2, applicantName);
            statement.setString(3, email);
            statement.executeUpdate();
        }
    }
}
