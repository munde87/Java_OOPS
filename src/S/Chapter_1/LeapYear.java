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
class LeapYear1{
    int yr;
    public void setYear(int y)
    {
        yr = y;
    }
    public boolean isLeapyear()
    {
        if((yr%100==0 && yr%400==0) || (yr%100!=0 && yr%4==0))
            return true;
        else
            return false;
    }
}

public class LeapYear {
      public static void main(String[] args)
    {
        LeapYear1 lp = new LeapYear1();
        lp.setYear(2024);
        if(lp.isLeapyear())
            System.out.println("It is a LeapYear");
        else
            System.out.println("It is not a LeapYear");
    }
}






