package com.studentmanagementsystem.dao;

import com.studentmanagementsystem.db.DBConnection;
import com.studentmanagementsystem.model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDao implements StudentDaoInterface {

    // ---------------- INSERT ----------------
    @Override
    public boolean insertStudent(Student s) {
        boolean flag = false;

        try (Connection con = DBConnection.createConnection();
             PreparedStatement pst = con.prepareStatement(
                     "INSERT INTO student_details(name, clg_name, city, percentage) VALUES (?,?,?,?)")) {

            pst.setString(1, s.getName());
            pst.setString(2, s.getCollegeName());
            pst.setString(3, s.getCity());
            pst.setDouble(4, s.getPercentage());

            int rows = pst.executeUpdate();
            flag = rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return flag;
    }

    // ---------------- DELETE ----------------
    @Override
    public boolean delete(int roll) {
        boolean flag = false;

        try (Connection con = DBConnection.createConnection();
             PreparedStatement pst = con.prepareStatement(
                     "DELETE FROM student_details WHERE rollnum = ?")) {

            pst.setInt(1, roll);

            int rows = pst.executeUpdate();
            flag = rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return flag;
    }

    // ---------------- SHOW ALL ----------------
    @Override
    public void showAllStudent() {

        try (Connection con = DBConnection.createConnection();
             PreparedStatement pst = con.prepareStatement(
                     "SELECT * FROM student_details");
             ResultSet res = pst.executeQuery()) {

            System.out.println("\n================ STUDENT DETAILS ================");
            System.out.printf("%-10s %-20s %-25s %-12s %-15s%n",
                    "Roll No", "Name", "College", "Percentage", "City");
            System.out.println("--------------------------------------------------------------------------");

            boolean found = false;

            while (res.next()) {
                found = true;
                System.out.printf("%-10d %-20s %-25s %-12.2f %-15s%n",
                        res.getInt("rollnum"),
                        res.getString("name"),
                        res.getString("clg_name"),
                        res.getDouble("percentage"),
                        res.getString("city"));
            }

            if (!found) {
                System.out.println("No student records found.");
            }

            System.out.println("==========================================================================\n");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------------- SHOW BY ID ----------------
    @Override
    public boolean showStudentById(int roll) {

        boolean flag = false;

        try (Connection con = DBConnection.createConnection();
             PreparedStatement pst = con.prepareStatement(
                     "SELECT * FROM student_details WHERE rollnum = ?")) {

            pst.setInt(1, roll);

            ResultSet res = pst.executeQuery();

            if (res.next()) {
                flag = true;

                System.out.println("\nStudent Found:");
                System.out.println("------------------------------------");
                System.out.println("Roll No: " + res.getInt("rollnum"));
                System.out.println("Name: " + res.getString("name"));
                System.out.println("College: " + res.getString("clg_name"));
                System.out.println("City: " + res.getString("city"));
                System.out.println("Percentage: " + res.getDouble("percentage"));
                System.out.println("------------------------------------");
            } else {
                System.out.println("Student not found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return flag;
    }

    // ---------------- UPDATE (Optional for now) ----------------
    @Override
    public boolean update(int roll, String update, int ch, Student s) {

        boolean flag = false;

        try (Connection con = DBConnection.createConnection();
             PreparedStatement pst = con.prepareStatement(
                     "UPDATE student_details SET name=?, clg_name=?, city=?, percentage=? WHERE rollnum=?")) {

            pst.setString(1, s.getName());
            pst.setString(2, s.getCollegeName());
            pst.setString(3, s.getCity());
            pst.setDouble(4, s.getPercentage());
            pst.setInt(5, roll);

            int rows = pst.executeUpdate();
            flag = rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return flag;
    }

}
