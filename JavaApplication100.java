/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */


package javaapplication100;

class Employee {
    protected String Name;
    protected double Salary;

    public Employee(String Name, double Salary) {
        this.Name = Name;
        this.Salary = Salary;
    }

    public void displayInfo() {
        System.out.println("Name: " + Name);
        System.out.println("Salary: " + Salary);
    }
}
class Manager extends Employee {
    private final String department;

    public Manager(String Name, double Salary, String department) {
        super(Name, Salary);
        this.department = department;
    }

    @Override
    public void displayInfo() {
        System.out.println("Manager Name: " + Name);
        System.out.println("Manager Salary: " + Salary);
        System.out.println("Manager Department" + department);
            
    }

    public String getDepartment() {
        return department;
    }
}

public class JavaApplication100 {
    public static void main(String[] args) {

        Employee emp = new Manager("Ahmed", 15000, "IT");

        emp.displayInfo();

        if (emp instanceof Manager) {
            Manager m = (Manager) emp;
            System.out.println("Department: " + m.getDepartment());
        }
    }
}

