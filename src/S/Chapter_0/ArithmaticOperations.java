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

class ArthmaticOpr
{
    double num;
    double num2;
    public void setValues(double a, double b)
    {
        num = a;
        num2 = b;
      
    }
    public double getAdd()
    {
       double add = num + num2;
       return add;
    }
        public double getSub()
    {
       double sub = num - num2;
       return sub;
    }
        
         public double getMul()
    {
       double mul = num * num2;
       return mul;
    }   
         
        public double getDiv()
    {
       double div = num / num2;
       return div;
    }     
   
        public double getMod()
    {
       double mod = num % num2;
       return mod;
    }
        
        
    
}

public class ArithmaticOperations {
    
    public static void main(String[] args)
    {
        ArthmaticOpr ar = new  ArthmaticOpr();
        ar.setValues(2.0, 4.0);
        double a = ar.getAdd();
        System.out.println("Addition: "+a);
                
        a = ar.getSub();
        System.out.println("Subtraction: "+a);
        
        a = ar.getMul();
        System.out.println("Multiplication: "+a);
        
        a = ar.getDiv();
        System.out.println("Division: "+a);
        
        a = ar.getMod();
        System.out.println("Modulus: "+a);
    }
}
