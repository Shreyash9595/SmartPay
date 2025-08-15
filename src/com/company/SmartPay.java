package com.company;

import java.util.Scanner;

interface Salary {
    double calculateSalary();
}

abstract class Employee {
    private int empId;
    private String name;
    private String designation;

    public Employee(int empId, String name, String designation) {
        this.empId = empId;
        this.name = name;
        this.designation = designation;
    }

    public int getEmpId() {
        return empId;
    }
    public String getName() {
        return name;
    }
    public String getDesignation() {
        return designation;
    }

    public void displayInfo() {
        System.out.println("ID: " + empId + ", Name: " + name + ", Designation: " + designation);
    }

    public abstract double calculateSalary();
}

class FullTimeEmployee extends Employee implements Salary {
    private double baseSalary;
    private double bonus;
    private double tax;

    public FullTimeEmployee(int empId, String name, String designation,
                            double baseSalary, double bonus, double tax) {
        super(empId, name, designation);
        this.baseSalary = baseSalary;
        this.bonus = bonus;
        this.tax = tax;
    }

    public double getBaseSalary() {
        return baseSalary;
    }
    public double getBonus() {
        return bonus;
    }
    public double getTax() {
        return tax;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + bonus - tax;
    }
}

class PartTimeEmployee extends Employee implements Salary {
    private int hoursWorked;
    private double hourlyRate;

    public PartTimeEmployee(int empId, String name, String designation,
                            int hoursWorked, double hourlyRate) {
        super(empId, name, designation);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }
    public double getHourlyRate() {
        return hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}

public class SmartPay {
    static Scanner sc = new Scanner(System.in);
    static Employee[] employees = new Employee[100];
    static int empCount = 0;

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n=== SmartPay: Employee Salary Management ===");
            System.out.println("1. Add Full-Time Employee");
            System.out.println("2. Add Part-Time Employee");
            System.out.println("3. View Employees");
            System.out.println("4. Generate Salary Slips");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();  // consume newline

            switch (choice) {
                case 1:
                    addFullTimeEmployee();
                    break;
                case 2:
                    addPartTimeEmployee();
                    break;
                case 3:
                    viewEmployees();
                    break;
                case 4:
                    generateSalarySlips();
                    break;
                case 5:
                    System.out.println("Exiting SmartPay. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);

        sc.close();
    }

    static void addFullTimeEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Designation: ");
        String designation = sc.nextLine();

        System.out.print("Enter Base Salary: ");
        double baseSalary = sc.nextDouble();

        System.out.print("Enter Bonus: ");
        double bonus = sc.nextDouble();

        System.out.print("Enter Tax: ");
        double tax = sc.nextDouble();

        employees[empCount++] = new FullTimeEmployee(id, name, designation, baseSalary, bonus, tax);
        System.out.println("Full-Time Employee added successfully!");
    }

    static void addPartTimeEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Designation: ");
        String designation = sc.nextLine();

        System.out.print("Enter Hours Worked: ");
        int hoursWorked = sc.nextInt();

        System.out.print("Enter Hourly Rate: ");
        double hourlyRate = sc.nextDouble();

        employees[empCount++] = new PartTimeEmployee(id, name, designation, hoursWorked, hourlyRate);
        System.out.println("Part-Time Employee added successfully!");
    }

    static void viewEmployees() {
        if (empCount == 0) {
            System.out.println("No employees found.");
            return;
        }

        System.out.println("\n--- Employee List ---");
        for (int i = 0; i < empCount; i++) {
            employees[i].displayInfo();
        }
    }

    static void generateSalarySlips() {
        if (empCount == 0) {
            System.out.println("No employees found.");
            return;
        }

        System.out.println("\n--- Salary Slips ---");
        for (int i = 0; i < empCount; i++) {
            employees[i].displayInfo();
            System.out.println("Salary: ₹" + employees[i].calculateSalary());
            System.out.println("-----------------------");
        }
    }
}