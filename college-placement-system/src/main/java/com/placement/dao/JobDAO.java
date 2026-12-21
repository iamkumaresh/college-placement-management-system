
package com.placement.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.placement.config.DBConnection;

public class JobDAO {

    // CREATE JOB
    public void addJob(int companyId, String jobTitle,
                       double salaryPackage, double minCgpa) {

        String sql = "INSERT INTO job (company_id, job_title, `package`, min_cgpa) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, companyId);
            ps.setString(2, jobTitle);
            ps.setDouble(3, salaryPackage);
            ps.setDouble(4, minCgpa);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Job added successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Error adding job: " + e.getMessage());
        }
    }

    // READ ALL JOBS
    public void getAllJobs() {

        String sql = "SELECT j.job_id, c.company_name, j.job_title, j.`package`, j.min_cgpa "
                   + "FROM job j JOIN company c ON j.company_id = c.company_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========== JOB RECORDS ==========");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("job_id") + " | " +
                    rs.getString("company_name") + " | " +
                    rs.getString("job_title") + " | " +
                    rs.getDouble("package") + " | " +
                    rs.getDouble("min_cgpa")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving jobs: " + e.getMessage());
        }
    }

    // UPDATE JOB
    public void updateJob(int jobId, String jobTitle,
                          double salaryPackage, double minCgpa) {

        String sql = "UPDATE job SET job_title = ?, `package` = ?, min_cgpa = ? WHERE job_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, jobTitle);
            ps.setDouble(2, salaryPackage);
            ps.setDouble(3, minCgpa);
            ps.setInt(4, jobId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Job updated successfully!");
            } else {
                System.out.println("Job not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error updating job: " + e.getMessage());
        }
    }

    // DELETE JOB
    public void deleteJob(int jobId) {

        String sql = "DELETE FROM job WHERE job_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, jobId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Job deleted successfully!");
            } else {
                System.out.println("Job not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting job: " + e.getMessage());
        }
    }
}
