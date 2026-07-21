package com.hms.main;

import com.hms.dao.AppointmentDAO;
import com.hms.dao.DoctorDAO;
import com.hms.dao.PatientDAO;
import com.hms.model.Doctor;
import com.hms.model.Patient;

import java.util.Scanner;

public class HospitalManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PatientDAO patientDAO = new PatientDAO();
        DoctorDAO doctorDAO = new DoctorDAO();
        AppointmentDAO appointmentDAO = new AppointmentDAO();

        while (true) {

            System.out.println("\n===== Hospital Management System =====");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Add Doctor");
            System.out.println("4. View Doctors");
            System.out.println("5. Book Appointment");
            System.out.println("6. View Appointments");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Patient Name: ");
                    String patientName = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Gender: ");
                    String gender = sc.nextLine();

                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();
                    while(!phone.matches("[0-9]{10}"))
                    {
                        System.out.println("Invalid Phone Number!");
                        System.out.print("Enter Phone Number: ");
                        phone = sc.nextLine();
                    }

                    System.out.print("Enter Address: ");
                    String address = sc.nextLine();

                    Patient patient = new Patient(0, patientName, age, gender, phone, address);
                    patientDAO.addPatient(patient);
                    break;

                case 2:

                    patientDAO.viewPatients();
                    break;

                case 3:

                    System.out.print("Enter Doctor Name: ");
                    String doctorName = sc.nextLine();

                    System.out.print("Enter Specialization: ");
                    String specialization = sc.nextLine();



                    while(true) {
                        System.out.print("Enter Phone: ");
                        phone = sc.nextLine();

                        if (phone.matches("[0-9]{10}")) {
                            break;
                        } else {
                            System.out.println("Invalid phone number! Enter 10 digit number:");
                        }
                    }

                    Doctor doctor = new Doctor(0, doctorName, specialization, phone);
                    doctorDAO.addDoctor(doctor);
                    break;

                case 4:

                    doctorDAO.viewDoctors();
                    break;

                case 5:

                    appointmentDAO.bookAppointment();
                    break;

                case 6:

                    appointmentDAO.viewAppointments();
                    break;

                case 7:

                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);
                    break;

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }
}