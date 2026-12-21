
package com.placement.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.placement.config.DBConnection;

public class CompanyDAO {

    // CREATE COMPANY
    public void addCompany(String name, String location, String industry) {

        String sql = "INSERT INTO company (company_name, location, industry) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, location);
            ps.setString(3, industry);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Company added successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Error adding company: " + e.getMessage());
        }
    }

    // READ ALL COMPANIES
    public void getAllCompanies() {

        String sql = "SELECT * FROM company";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========== COMPANY RECORDS ==========");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("company_id") + " | " +
                    rs.getString("company_name") + " | " +
                    rs.getString("location") + " | " +
                    rs.getString("industry")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving companies: " + e.getMessage());
        }
    }

    // UPDATE COMPANY
    public void updateCompany(int companyId, String name,
                              String location, String industry) {

        String sql = "UPDATE company SET company_name = ?, location = ?, industry = ? WHERE company_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, location);
            ps.setString(3, industry);
            ps.setInt(4, companyId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Company updated successfully!");
            } else {
                System.out.println("Company not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error updating company: " + e.getMessage());
        }
    }

    // DELETE COMPANY
    public void deleteCompany(int companyId) {

        String sql = "DELETE FROM company WHERE company_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, companyId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Company deleted successfully!");
            } else {
                System.out.println("Company not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting company: " + e.getMessage());
        }
    }
}
