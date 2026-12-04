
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

class Steel{
    int hardness;
    double carbon;
    int tensile;
    
    Steel(int h, double c, int t){
        hardness = h;
        carbon = c;
        tensile = t;
    }
    
    public void getSteelGrade(){
        if((hardness >= 50)&&(carbon >= 0.7)&&(tensile >= 5600)){
            System.out.println("Grade 10");
        }
        else if((hardness >= 50)&&(carbon >= 0.7)){
            System.out.println("Grade 9");
        }
        else if((carbon >= 0.7)&&(tensile >= 5600)){
            System.out.println("Grade 8");
        }
        else if((hardness >= 50)&&(tensile >= 5600)){
            System.out.println("Grade 7");
        }
        else if((hardness >= 50)||(carbon >= 0.7)||(tensile >= 5600)){
            System.out.println("Grade 6");
        }
        else{
            System.out.println("Grade 5");
        }
    }
}

public class SteelGrade {
       public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Please enter the hardness of steel: ");
        int h = sc.nextInt();
        System.out.print("Please enter the carbon content of steel: ");
        double c = sc.nextDouble();
        System.out.print("Please enter the tensile strength of steel: ");
        int t = sc.nextInt();
        Steel s = new Steel(h, c, t);
        s.getSteelGrade();
    }
}
