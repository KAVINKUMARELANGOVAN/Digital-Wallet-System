package com.wallet.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

import com.wallet.util.DBConnection;

public class WalletDAOImpl implements WalletDAO {

    Scanner sc = new Scanner(System.in);

    // Create Account
    @Override
    public void createAccount() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.println("Enter Name:");
           
            String name = sc.nextLine();

            System.out.println("Enter Phone Number:");
            String phone = sc.nextLine();

            System.out.println("Set 4 Digit PIN:");
            int pin = sc.nextInt();

            String query =
            "INSERT INTO users(name, phone, pin, balance) VALUES(?,?,?,?)";

            PreparedStatement ps =
            con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setInt(3, pin);
            ps.setDouble(4, 0);

            int rows = ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if(rs.next()) {

                System.out.println(
                "Account Created Successfully");

                System.out.println(
                "Your User ID is: " + rs.getInt(1));
            }

        } catch (Exception e) {

            System.out.println(
            "Error While Creating Account");

            e.printStackTrace();
        }
    }    // Recharge Wallet
    @Override
    public void rechargeWallet() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.println("Enter User ID:");
            int id = sc.nextInt();

            System.out.println("Enter Recharge Amount:");
            double amount = sc.nextDouble();

            String query =
            "UPDATE users SET balance = balance + ? WHERE user_id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, amount);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if(rows > 0) {
                System.out.println("Wallet Recharged Successfully");
            } else {
                System.out.println("User Not Found");
            }

        } catch (Exception e) {

            System.out.println("Recharge Failed");
            e.printStackTrace();
        }
    }

    // Transfer Money
    @Override
    public void transferMoney() {

        try {

            Connection con = DBConnection.getConnection();

            // Transaction Start
            con.setAutoCommit(false);

            System.out.println("Enter Sender ID:");
            int senderId = sc.nextInt();

            System.out.println("Enter PIN:");
            int pin = sc.nextInt();

            // Verify PIN
            String verifyQuery =
            "SELECT * FROM users WHERE user_id = ? AND pin = ?";

            PreparedStatement verifyPs =
            con.prepareStatement(verifyQuery);

            verifyPs.setInt(1, senderId);
            verifyPs.setInt(2, pin);

            ResultSet rs = verifyPs.executeQuery();

            if(!rs.next()) {

                System.out.println("Invalid PIN");
                return;
            }

            double balance = rs.getDouble("balance");

            System.out.println("Enter Receiver ID:");
            int receiverId = sc.nextInt();

            System.out.println("Enter Amount:");
            double amount = sc.nextDouble();

            if(balance < amount) {

                System.out.println("Insufficient Balance");
                return;
            }

            // Deduct Money
            String deductQuery =
            "UPDATE users SET balance = balance - ? WHERE user_id = ?";

            PreparedStatement deductPs =
            con.prepareStatement(deductQuery);

            deductPs.setDouble(1, amount);
            deductPs.setInt(2, senderId);

            deductPs.executeUpdate();

            // Add Money
            String addQuery =
            "UPDATE users SET balance = balance + ? WHERE user_id = ?";

            PreparedStatement addPs =
            con.prepareStatement(addQuery);

            addPs.setDouble(1, amount);
            addPs.setInt(2, receiverId);

            addPs.executeUpdate();

            // Insert Transaction History
            String transactionQuery =
            "INSERT INTO transactions(sender_id, receiver_id, amount, transaction_type) VALUES(?,?,?,?)";

            PreparedStatement tps =
            con.prepareStatement(transactionQuery);

            tps.setInt(1, senderId);
            tps.setInt(2, receiverId);
            tps.setDouble(3, amount);
            tps.setString(4, "Money Transfer");

            tps.executeUpdate();

            // Commit Transaction
            con.commit();

            System.out.println("Money Transferred Successfully");

        } catch (Exception e) {

            System.out.println("Transfer Failed");
            e.printStackTrace();
        }
    }

    // Check Balance
    @Override
    public void checkBalance() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.println("Enter User ID:");
            int id = sc.nextInt();

            String query =
            "SELECT balance FROM users WHERE user_id = ?";

            PreparedStatement ps =
            con.prepareStatement(query);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                System.out.println(
                "Current Balance: " +
                rs.getDouble("balance"));

            } else {

                System.out.println("User Not Found");
            }

        } catch (Exception e) {

            System.out.println("Unable To Fetch Balance");
            e.printStackTrace();
        }
    }

    // Transaction History
    @Override
    public void transactionHistory() {

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs =
            st.executeQuery("SELECT * FROM transactions");

            while(rs.next()) {

                System.out.println("----------------------------");

                System.out.println(
                "Transaction ID : " +
                rs.getInt("transaction_id"));

                System.out.println(
                "Sender ID      : " +
                rs.getInt("sender_id"));

                System.out.println(
                "Receiver ID    : " +
                rs.getInt("receiver_id"));

                System.out.println(
                "Amount         : " +
                rs.getDouble("amount"));

                System.out.println(
                "Type           : " +
                rs.getString("transaction_type"));

                System.out.println(
                "Date           : " +
                rs.getTimestamp("transaction_date"));
            }

        } catch (Exception e) {

            System.out.println("Unable To Fetch Transactions");
            e.printStackTrace();
        }
    }
}