package com.hms.dao;

import com.hms.model.Patient;
import com.hms.db.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PatientDAO {

    public void addPatient(Patient patient) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO Patients(name, age, gender, phone, address) VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, patient.getName());
            ps.setInt(2, patient.getAge());
            ps.setString(3, patient.getGender());
            ps.setString(4, patient.getPhone());
            ps.setString(5, patient.getAddress());

            ps.executeUpdate();

            System.out.println("Patient Added Successfully!");

            ps.close();
            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }


    public void viewPatients() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM Patients";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                System.out.println("-------------------");
                System.out.println("Patient ID: " + rs.getInt("patient_id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Gender: " + rs.getString("gender"));
                System.out.println("Phone: " + rs.getString("phone"));
                System.out.println("Address: " + rs.getString("address"));
            }

            rs.close();
            ps.close();
            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }


    public void searchPatient(int patientId) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM Patients WHERE patient_id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, patientId);

            ResultSet rs = ps.executeQuery();


            if(rs.next()) {

                System.out.println("-------------------");
                System.out.println("Patient ID: " + rs.getInt("patient_id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Gender: " + rs.getString("gender"));
                System.out.println("Phone: " + rs.getString("phone"));
                System.out.println("Address: " + rs.getString("address"));

            } else {

                System.out.println("Patient Not Found!");

            }

            rs.close();
            ps.close();
            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }


    public void updatePatient(Patient patient) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "UPDATE Patients SET name=?, age=?, gender=?, phone=?, address=? WHERE patient_id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, patient.getName());
            ps.setInt(2, patient.getAge());
            ps.setString(3, patient.getGender());
            ps.setString(4, patient.getPhone());
            ps.setString(5, patient.getAddress());
            ps.setInt(6, patient.getPatientId());

            ps.executeUpdate();

            System.out.println("Patient Updated Successfully!");

            ps.close();
            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }


    public void deletePatient(int patientId) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "DELETE FROM Patients WHERE patient_id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, patientId);

            ps.executeUpdate();

            System.out.println("Patient Deleted Successfully!");

            ps.close();
            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}