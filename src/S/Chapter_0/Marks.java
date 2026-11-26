/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.Chapter_0;

/**
 *
 * @author Dell
 */
import java.util.Scanner;

class Student {
    double sub1, sub2, sub3, sub4, sub5;

    void setMarks(double m1, double m2, double m3, double m4, double m5) {
        sub1 = m1;
        sub2 = m2;
        sub3 = m3;
        sub4 = m4;
        sub5 = m5;
    }

    double getAggregate() {
        return sub1 + sub2 + sub3 + sub4 + sub5;
    }

    double getPercentage() {
        return (getAggregate() / 500.0) * 100;
    }
}

public class Marks {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Student s = new Student();

        System.out.println("Enter the marks obtained in five subjects (out of 100 each):");
        
        System.out.print("Subject 1: ");
        double m1 = scanner.nextDouble();
        
        System.out.print("Subject 2: ");
        double m2 = scanner.nextDouble();
        
        System.out.print("Subject 3: ");
        double m3 = scanner.nextDouble();
        
        System.out.print("Subject 4: ");
        double m4 = scanner.nextDouble();
        
        System.out.print("Subject 5: ");
        double m5 = scanner.nextDouble();

        s.setMarks(m1, m2, m3, m4, m5);

        System.out.println("Aggregate Marks: " + s.getAggregate() + " / 500");
        System.out.println("Percentage Marks: " +s.getPercentage());

       
    }
}
