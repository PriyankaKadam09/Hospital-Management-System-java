package com.hms.dao;

import com.hms.model.Appointment;
import com.hms.db.DBConnection;

import java.sql.*;
import java.util.Scanner;

public class AppointmentDAO {

    Scanner sc = new Scanner(System.in);

    public void bookAppointment() {

        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Patient ID: ");
            int patientId = sc.nextInt();

            System.out.print("Enter Doctor ID: ");
            int doctorId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Appointment Date (YYYY-MM-DD): ");
            String appointmentDate = sc.nextLine();

            String query = "INSERT INTO appointments(patient_id, doctor_id, appointment_date) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, patientId);
            ps.setInt(2, doctorId);
            ps.setString(3, appointmentDate);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Appointment Booked Successfully!");
            } else {
                System.out.println("Appointment Booking Failed!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewAppointments() {

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM appointments";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("\n----- Appointments -----");

            while (rs.next()) {

                System.out.println(
                        "Appointment ID : " + rs.getInt("appointment_id"));
                System.out.println(
                        "Patient ID     : " + rs.getInt("patient_id"));
                System.out.println(
                        "Doctor ID      : " + rs.getInt("doctor_id"));
                System.out.println(
                        "Date           : " + rs.getString("appointment_date"));
                System.out.println("------------------------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}