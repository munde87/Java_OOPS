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

class DayYear1{
    int year;
    
    public void setYear(int y){
        year = y;
    }
    
    public void getDay(){
        long totdays = (year -1) * 365L + (year -1)/4 - (year -1)/100 + (year -1)/400 + 1;
        int day = (int)(totdays%7);
           if (day == 0)
           System.out.println("It is a sunday");
           
           else if (day == 1)
           System.out.println("It is a monday");

            else if (day == 2)
            System.out.println("It is a tuesday");

            else if (day == 3)
            System.out.println("It is a wensday");

            else if (day == 4)
            System.out.println("It is a thursday");

            else if (day == 5)
            System.out.println("It is a friday");

            else 
            System.out.println("It is a saturday");

    }
}

public class DayYear {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Please enter the year: ");
        int y = sc.nextInt();
        DayYear1 ob = new DayYear1();
        ob.setYear(y);
        ob.getDay();
        
    }
    
}
