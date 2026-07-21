package com.hms.dao;

import com.hms.model.Doctor;

import com.hms.db.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DoctorDAO {


    // Add Doctor
    public void addDoctor(Doctor doctor) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO Doctors(name, specialization, phone) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, doctor.getName());
            ps.setString(2, doctor.getSpecialization());
            ps.setString(3, doctor.getPhone());

            ps.executeUpdate();

            System.out.println("Doctor Added Successfully!");

            ps.close();
            con.close();

        } catch(Exception e) {

            e.printStackTrace();

        }
    }



    // View Doctors
    public void viewDoctors() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM Doctors";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();


            while(rs.next()) {

                System.out.println("--------------------");
                System.out.println("Doctor ID: " + rs.getInt("doctor_id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Specialization: " + rs.getString("specialization"));
                System.out.println("Phone: " + rs.getString("phone"));

            }


            rs.close();
            ps.close();
            con.close();


        } catch(Exception e) {

            e.printStackTrace();

        }
    }
}