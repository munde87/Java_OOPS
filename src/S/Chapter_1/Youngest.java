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

class Youngest1{
    int ram,shyam,ajay;
    
    public void setAge(int ram, int shyam, int ajay){
        this.ram = ram;
        this.shyam = shyam;
        this.ajay = ajay;
    }
    
    public void getYoungest(){
        if(ram<shyam){
            if(ram<ajay){
                System.out.println("The ram is youngest");
            }
            else{
                System.out.println("ajay is youngest");
            }
        }
        else {
            if(ajay<shyam){
            System.out.println("ajay is youngest");
            }
            else{
                System.out.println("Shyam is youngest");
            }
            
        }
    }
    
}

public class Youngest {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        Youngest1 y = new Youngest1();
        System.out.print("Please enter the age of Ram: ");
        int r = sc.nextInt();
        System.out.print("Please enter the age of Shyam: ");
        int s = sc.nextInt();
        System.out.print("Please enter the age of Ajay: ");
        int a = sc.nextInt();
        y.setAge(r,s,a);
        y.getYoungest();
        
    }
}
