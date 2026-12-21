
package com.placement.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.placement.config.DBConnection;

public class ApplicationDAO {

    // CREATE APPLICATION
    public void applyForJob(int studentId, int jobId) {

        String sql = "INSERT INTO application "
                   + "(student_id, job_id, apply_date, status) "
                   + "VALUES (?, ?, CURDATE(), ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setInt(2, jobId);
            ps.setString(3, "Pending");

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Application submitted successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Error submitting application: " + e.getMessage());
        }
    }

    // READ ALL APPLICATIONS
    public void getAllApplications() {

        String sql = "SELECT a.application_id, s.name, "
                   + "c.company_name, j.job_title, "
                   + "a.apply_date, a.status "
                   + "FROM application a "
                   + "JOIN student s ON a.student_id = s.student_id "
                   + "JOIN job j ON a.job_id = j.job_id "
                   + "JOIN company c ON j.company_id = c.company_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========== APPLICATION RECORDS ==========");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("application_id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("company_name") + " | " +
                    rs.getString("job_title") + " | " +
                    rs.getDate("apply_date") + " | " +
                    rs.getString("status")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving applications: " + e.getMessage());
        }
    }

    // UPDATE APPLICATION STATUS
    public void updateApplicationStatus(int applicationId, String status) {

        String sql = "UPDATE application SET status = ? WHERE application_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, applicationId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Application status updated successfully!");
            } else {
                System.out.println("Application not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error updating application: " + e.getMessage());
        }
    }

    // DELETE APPLICATION
    public void deleteApplication(int applicationId) {

        String sql = "DELETE FROM application WHERE application_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, applicationId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Application deleted successfully!");
            } else {
                System.out.println("Application not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting application: " + e.getMessage());
        }
    }
}
