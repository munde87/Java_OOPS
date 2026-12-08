/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.Chapter_1;

/**
 *
 * @author Dell
 */
import java.util.Scanner;

class Library{
    int day;
    
    Library(int day){
        this.day = day;
    }
    
    public void getFine(){
        double fine = 0;
        if(day > 0 && day <= 5){
        fine = 0.50 * day;
        System.out.println("Total fine rs: " +fine+ " Late days: " +day);
        }

        else if(day > 5 && day <= 10){
        fine = 2.5 * day;
        System.out.println("Total fine rs: " +fine+ " Late days: " +day);
}
        else if(day > 10 && day <= 30){
        fine = 2.5 + 5 + (day-10) * 5.0;

        System.out.println("Total fine rs: " +fine+ " Late days: " +day);
        }
        else {
        System.out.println("memebership cancelled");
        }

    }
}

public class LibraryCharge {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Please enter the late days: ");
        int day = sc.nextInt();
        Library l = new Library(day);
        l.getFine();
        
    }
}
