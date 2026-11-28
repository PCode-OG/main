package com.paul;
import java.util.Scanner;

    class Person {
        private String name;
        private String contactNum;

        public void setName(String n) {
            this.name = n;
        }
        public String getName() {
            return name;
        }
        public void setContactNum(String c) {
            this.contactNum = c;
        }
        public String getContactNum() {
            return contactNum;
        }
    }
    class Student extends Person {
        private String program;
        private int yearLevel;
    public void setProgram(String p) {
        this.program = p;
    }
    public String getProgram() {
        return program;
    }
    public void setYearLevel(int y) {
        yearLevel = y;
    }
    public int getYearLevel() {
        return yearLevel;
    }
}
class Employee extends Person {
 private double salary;
 private String department;

    public void setSalary(double s) {
        this.salary = s;
    }
    public double getSalary() {
        return salary;
    }
    public void setDepartment(String d) {
        this.department = d;
    }
    public String getDepartment() {
        return department;
    }
}
class Faculty extends Employee {
    private boolean status;
    
    Faculty(boolean s) {
        this.status = s;
    }
    public boolean IsRegular() {
        return status;
    }
}
public class CollegeList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Press E for Employee, S for Student, F for Faculty: ");
        String choice = sc.nextLine().toUpperCase();
        
        while (!choice.equals("E") && !choice.equals("S") && !choice.equals("F")) {
            System.out.print("Invalid choice. Please enter E, S, or F: ");
            choice = sc.nextLine().toUpperCase();
        }
        if (choice.equals("E")) {
            Employee emp = new Employee();
            System.out.print("Enter employee's name, contact number, salary, and department: ");
            System.out.println("Press Enter after each input.");
            emp.setName(sc.nextLine());
            emp.setContactNum(sc.nextLine());
            emp.setSalary(Double.parseDouble(sc.nextLine()));
            emp.setDepartment(sc.nextLine());

        } else if (choice.equals("F")) {
            System.out.print("Enter faculty member's name, contact number, salary, and department: ");
            System.out.println("Press Enter after each input.");
            String name = sc.nextLine();
            String contactNum = sc.nextLine();
            double salary = sc.nextDouble();
            sc.nextLine(); // consume newline
            String department = sc.nextLine();
            System.out.print("Is the faculty member regular? (Y/N): ");
            String regularChoice = sc.nextLine().toUpperCase();

            Faculty fac = new Faculty(regularChoice.equals("Y"));
            fac.setName(name);
            fac.setContactNum(contactNum);
            fac.setSalary(salary);
            fac.setDepartment(department);

            System.out.println("\nFaculty Details:");
            System.out.println("Name: " + fac.getName());
            System.out.println("Contact Number: " + fac.getContactNum());
            System.out.println("Salary: " + fac.getSalary());
            System.out.println("Department: " + fac.getDepartment()); 
            if (fac.IsRegular()) {
                System.out.println("Status: Regular/Tenured");
            } else {
                System.out.println("Status: Not Regular/Tenured");
            }

            } else if (choice.equals("S")) {
            Student stu = new Student();
            System.out.print("Enter student's name, contact number, program and year level (year 1-4): ");
            System.out.println("Press Enter after each input.");
            stu.setName(sc.nextLine());
            stu.setContactNum(sc.nextLine());
            stu.setProgram(sc.nextLine());
            stu.setYearLevel(sc.nextInt());
            
            System.out.println("\nStudent Details:");
            System.out.println("Name: " + stu.getName());
            System.out.println("Contact Number: " + stu.getContactNum());
            System.out.println("Program: " + stu.getProgram());
            System.out.println("Year Level: " + stu.getYearLevel());
        }
        sc.close();
}
}