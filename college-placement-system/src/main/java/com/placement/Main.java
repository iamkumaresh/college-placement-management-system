package com.placement;

import java.util.Scanner;
import com.placement.dao.StudentDAO;
import com.placement.dao.CompanyDAO;
import com.placement.dao.JobDAO;
import com.placement.dao.ApplicationDAO;
import com.placement.dao.InterviewDAO;


public class Main {

    static Scanner sc = new Scanner(System.in);
    static StudentDAO studentDAO = new StudentDAO();
    static CompanyDAO companyDAO = new CompanyDAO();
    static JobDAO jobDAO = new JobDAO();
    static ApplicationDAO applicationDAO = new ApplicationDAO();
    static InterviewDAO interviewDAO = new InterviewDAO();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n======================================");
            System.out.println(" COLLEGE PLACEMENT & RECRUITMENT SYSTEM");
            System.out.println("======================================");
            System.out.println("1. Student Management");
            System.out.println("2. Company Management");
            System.out.println("3. Job Management");
            System.out.println("4. Application Management");
            System.out.println("5. Interview Management");
            System.out.println("0. Exit");
            System.out.println("======================================");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    studentMenu();
                    break;
                case 2:
                    companyMenu();
                    break;
                case 3:
                    jobMenu();
                    break;
                case 4:
                    applicationMenu();
                    break;
                case 5:
                    interviewMenu();
                    break;
                case 0:
                    System.out.println("Thank you for using the system!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }

    public static void studentMenu() {

        int choice;

        do {
            System.out.println("\n========== STUDENT MANAGEMENT ==========");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student CGPA");
            System.out.println("4. Delete Student");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    System.out.print("Enter CGPA: ");
                    double cgpa = sc.nextDouble();

                    System.out.print("Enter Passing Year: ");
                    int year = sc.nextInt();

                    studentDAO.addStudent(name, email, department, cgpa, year);
                    break;

                case 2:
                    studentDAO.getAllStudents();
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    int updateId = sc.nextInt();

                    System.out.print("Enter New CGPA: ");
                    double newCgpa = sc.nextDouble();

                    studentDAO.updateStudentCGPA(updateId, newCgpa);
                    break;

                case 4:
                    System.out.print("Enter Student ID to Delete: ");
                    int deleteId = sc.nextInt();

                    studentDAO.deleteStudent(deleteId);
                    break;

                case 0:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }


    public static void companyMenu() {

        int choice;

        do {
            System.out.println("\n========== COMPANY MANAGEMENT ==========");
            System.out.println("1. Add Company");
            System.out.println("2. View All Companies");
            System.out.println("3. Update Company");
            System.out.println("4. Delete Company");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Company Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Location: ");
                    String location = sc.nextLine();

                    System.out.print("Enter Industry: ");
                    String industry = sc.nextLine();

                    companyDAO.addCompany(name, location, industry);
                    break;

                case 2:
                    companyDAO.getAllCompanies();
                    break;

                case 3:
                    System.out.print("Enter Company ID: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Company Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Location: ");
                    String newLocation = sc.nextLine();

                    System.out.print("Enter New Industry: ");
                    String newIndustry = sc.nextLine();

                    companyDAO.updateCompany(
                        updateId, newName, newLocation, newIndustry
                    );
                    break;

                case 4:
                    System.out.print("Enter Company ID to Delete: ");
                    int deleteId = sc.nextInt();

                    companyDAO.deleteCompany(deleteId);
                    break;

                case 0:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }


    public static void jobMenu() {

        int choice;

        do {
            System.out.println("\n========== JOB MANAGEMENT ==========");
            System.out.println("1. Add Job");
            System.out.println("2. View All Jobs");
            System.out.println("3. Update Job");
            System.out.println("4. Delete Job");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Company ID: ");
                    int companyId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Job Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Package: ");
                    double salary = sc.nextDouble();

                    System.out.print("Enter Minimum CGPA: ");
                    double minCgpa = sc.nextDouble();

                    jobDAO.addJob(companyId, title, salary, minCgpa);
                    break;

                case 2:
                    jobDAO.getAllJobs();
                    break;

                case 3:
                    System.out.print("Enter Job ID: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Job Title: ");
                    String newTitle = sc.nextLine();

                    System.out.print("Enter New Package: ");
                    double newSalary = sc.nextDouble();

                    System.out.print("Enter New Minimum CGPA: ");
                    double newMinCgpa = sc.nextDouble();

                    jobDAO.updateJob(
                        updateId, newTitle, newSalary, newMinCgpa
                    );
                    break;

                case 4:
                    System.out.print("Enter Job ID to Delete: ");
                    int deleteId = sc.nextInt();

                    jobDAO.deleteJob(deleteId);
                    break;

                case 0:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }


    public static void applicationMenu() {

        int choice;

        do {
            System.out.println("\n========== APPLICATION MANAGEMENT ==========");
            System.out.println("1. Apply for Job");
            System.out.println("2. View All Applications");
            System.out.println("3. Update Application Status");
            System.out.println("4. Delete Application");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    int studentId = sc.nextInt();

                    System.out.print("Enter Job ID: ");
                    int jobId = sc.nextInt();

                    applicationDAO.applyForJob(studentId, jobId);
                    break;

                case 2:
                    applicationDAO.getAllApplications();
                    break;

                case 3:
                    System.out.print("Enter Application ID: ");
                    int updateId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter New Status (Pending/Selected/Rejected): ");
                    String status = sc.nextLine();

                    applicationDAO.updateApplicationStatus(updateId, status);
                    break;

                case 4:
                    System.out.print("Enter Application ID to Delete: ");
                    int deleteId = sc.nextInt();

                    applicationDAO.deleteApplication(deleteId);
                    break;

                case 0:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }


    public static void interviewMenu() {

        int choice;

        do {
            System.out.println("\n========== INTERVIEW MANAGEMENT ==========");
            System.out.println("1. Schedule Interview");
            System.out.println("2. View All Interviews");
            System.out.println("3. Update Interview Result");
            System.out.println("4. Delete Interview");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Application ID: ");
                    int applicationId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Interview Date (YYYY-MM-DD HH:MM:SS): ");
                    String interviewDate = sc.nextLine();

                    System.out.print("Enter Round Name (Technical/HR/Aptitude): ");
                    String roundName = sc.nextLine();

                    interviewDAO.addInterview(
                        applicationId, interviewDate, roundName
                    );
                    break;

                case 2:
                    interviewDAO.getAllInterviews();
                    break;

                case 3:
                    System.out.print("Enter Interview ID: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Result (Pending/Passed/Failed): ");
                    String result = sc.nextLine();

                    interviewDAO.updateInterviewResult(updateId, result);
                    break;

                case 4:
                    System.out.print("Enter Interview ID to Delete: ");
                    int deleteId = sc.nextInt();

                    interviewDAO.deleteInterview(deleteId);
                    break;

                case 0:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    

}
