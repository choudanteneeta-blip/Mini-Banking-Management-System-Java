package com.bank.dao;

import java.sql.*;

public class BankDAO {

    Connection conn = DBConnection.getConnection();

    // Create Account
    public void createAccount(String name, double balance) {
        try {
            String sql = "INSERT INTO account(name, balance) VALUES(?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setDouble(2, balance);

            ps.executeUpdate();

            System.out.println("==================================");
            System.out.println("   Account Created Successfully");
            System.out.println("==================================");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // Deposit
    public void deposit(int id, double amount) {
        try {

            String sql = "UPDATE account SET balance = balance + ? WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setDouble(1, amount);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                saveTransaction(id, "Deposit", amount);

                System.out.println("==================================");
                System.out.println(" Amount Deposited Successfully");
                System.out.println("==================================");

            } else {
                System.out.println("Account Not Found!");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // Withdraw
    public void withdraw(int id, double amount) {
        try {

            String checkSql = "SELECT balance FROM account WHERE id=?";
            PreparedStatement checkPs = conn.prepareStatement(checkSql);
            checkPs.setInt(1, id);

            ResultSet rs = checkPs.executeQuery();

            if (rs.next()) {

                double balance = rs.getDouble("balance");

                if (balance < amount) {
                    System.out.println("Insufficient Balance!");
                    return;
                }

                String sql = "UPDATE account SET balance = balance - ? WHERE id=?";

                PreparedStatement ps = conn.prepareStatement(sql);

                ps.setDouble(1, amount);
                ps.setInt(2, id);

                ps.executeUpdate();

                saveTransaction(id, "Withdraw", amount);

                System.out.println("==================================");
                System.out.println(" Amount Withdrawn Successfully");
                System.out.println("==================================");

            } else {
                System.out.println("Account Not Found!");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // Check Balance
    public void checkBalance(int id) {
        try {

            String sql = "SELECT * FROM account WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n========== ACCOUNT DETAILS ==========");
                System.out.println("Account ID : " + rs.getInt("id"));
                System.out.println("Name       : " + rs.getString("name"));
                System.out.println("Balance    : " + rs.getDouble("balance"));
                System.out.println("=====================================\n");

            } else {
                System.out.println("Account Not Found!");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // Save Transaction History
    public void saveTransaction(int accountId, String type, double amount) {

        try {

            String balanceSql = "SELECT balance FROM account WHERE id=?";

            PreparedStatement ps1 = conn.prepareStatement(balanceSql);

            ps1.setInt(1, accountId);

            ResultSet rs = ps1.executeQuery();

            double balance = 0;

            if (rs.next()) {
                balance = rs.getDouble("balance");
            }

            String sql = "INSERT INTO transaction_history(account_id, transaction_type, amount, balance_after) VALUES(?,?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, accountId);
            ps.setString(2, type);
            ps.setDouble(3, amount);
            ps.setDouble(4, balance);

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println(e);
        }

    }
 // View All Accounts
    public void viewAllAccounts() {

        try {

            String sql = "SELECT * FROM account";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n===================================================");
            System.out.printf("%-5s %-20s %-15s\n", "ID", "NAME", "BALANCE");
            System.out.println("===================================================");

            while (rs.next()) {

                System.out.printf("%-5d %-20s %-15.2f\n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("balance"));
            }

            System.out.println("===================================================");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

}