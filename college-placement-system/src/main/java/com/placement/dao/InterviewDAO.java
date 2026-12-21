
package com.placement.dao;

import com.placement.config.DBConnection;
import java.sql.*;

public class InterviewDAO {

    // CREATE: Add a new interview
    public void addInterview(int applicationId, String interviewDate,
                             String roundName) {

        String sql = "INSERT INTO interview " +
                     "(application_id, interview_date, round_name) " +
                     "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, applicationId);
            ps.setString(2, interviewDate);
            ps.setString(3, roundName);

            ps.executeUpdate();
            System.out.println("Interview added successfully!");

        } catch (SQLException e) {
            System.out.println("Error adding interview: " + e.getMessage());
        }
    }

    // READ: Display all interviews
    public void getAllInterviews() {

        String sql = "SELECT i.interview_id, s.name, c.company_name, " +
                     "j.job_title, i.interview_date, i.round_name, i.result " +
                     "FROM interview i " +
                     "JOIN application a ON i.application_id = a.application_id " +
                     "JOIN student s ON a.student_id = s.student_id " +
                     "JOIN job j ON a.job_id = j.job_id " +
                     "JOIN company c ON j.company_id = c.company_id " +
                     "ORDER BY i.interview_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========== INTERVIEW RECORDS ==========");

            while (rs.next()) {
                System.out.println("Interview ID: " + rs.getInt("interview_id"));
                System.out.println("Student: " + rs.getString("name"));
                System.out.println("Company: " + rs.getString("company_name"));
                System.out.println("Job: " + rs.getString("job_title"));
                System.out.println("Date: " + rs.getString("interview_date"));
                System.out.println("Round: " + rs.getString("round_name"));
                System.out.println("Result: " + rs.getString("result"));
                System.out.println("---------------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error fetching interviews: " + e.getMessage());
        }
    }

    // UPDATE: Update interview result
    public void updateInterviewResult(int interviewId, String result) {

        String sql = "UPDATE interview SET result = ? WHERE interview_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, result);
            ps.setInt(2, interviewId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Interview result updated successfully!");
            } else {
                System.out.println("Interview not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error updating interview: " + e.getMessage());
        }
    }

    // DELETE: Delete an interview
    public void deleteInterview(int interviewId) {

        String sql = "DELETE FROM interview WHERE interview_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, interviewId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Interview deleted successfully!");
            } else {
                System.out.println("Interview not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting interview: " + e.getMessage());
        }
    }
}
