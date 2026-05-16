
public class EmployeeSalarySystem {

    // Salary for one employee
    public int salary(int basicSalary, int bonus) {
        return basicSalary + bonus;
    }

    // Salary for employee with overtime
    public int salary(int basicSalary, int bonus, int overtime) {
        return basicSalary + bonus + overtime;
    }

    // Salary using double values
    public double salary(double basicSalary, double bonus) {
        return basicSalary + bonus;
    }

    // Employee details
    public String salary(String employeeName, String department) {
        return "Employee: " + employeeName +
                ", Department: " + department;
    }

    public static void main(String[] args) {

        EmployeeSalarySystem emp = new EmployeeSalarySystem();

        // Salary with bonus
        System.out.println("Total Salary: " +
                emp.salary(25000, 5000));

        // Salary with bonus and overtime
        System.out.println("Total Salary with Overtime: " +
                emp.salary(30000, 4000, 2000));

        // Double salary values
        System.out.println("Double Salary Calculation: " +
                emp.salary(45000.50, 5500.75));

        // Employee information
        System.out.println(emp.salary("Rahul", "IT"));
    }
}