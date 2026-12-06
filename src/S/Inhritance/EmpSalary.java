/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.Inhritance;

/**
 *
 * @author Dell
 */


class Employee {
    String name;
    double salary;

    void setEmployeeDetails(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    void showDetails() {
        System.out.println("Name: " + name + "\nBase Salary: " + salary);
    }
}

class Developer extends Employee {
    double bonus;

    void setBonus(double bonus) {
        this.bonus = bonus;
    }

    void calculateTotalSalary() {
        double total = salary + bonus;
        System.out.println("Name: " + name + "\nTotal Salary: " + total);
    }
}

public class EmpSalary {
        public static void main(String[] args) {
        Developer dev = new Developer();
        dev.setEmployeeDetails("Amit", 50000);
        dev.setBonus(10000);

        dev.showDetails();
        dev.calculateTotalSalary();
    }
}
}
