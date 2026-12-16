/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.refrencevar;

/**
 *
 * @author Dell
 */

class Complex{
    int real;
    int img;
    
    Complex(){
        
    }
    Complex(int r, int i){
        real = r;
        img = i;
    }
    
    public void diplay(){
        if(img<0){
            System.out.println(real + "-j" + Math.abs(img));
        }
        else{
           System.out.println(real + "+j" + img);

        }
    }
    
    public Complex addComplex(Complex c){
        Complex temp = new Complex();
        temp.real = real + c.real;
        temp.img = img + c.img;
        return temp;
    }
        public Complex subComplex(Complex c){
        Complex temp = new Complex();
        temp.real = real - c.real;
        temp.img = img - c.img;
        return temp;
    }
    
        public Complex mulComplex(Complex c){
        Complex temp = new Complex();
        temp.real = real * c.real;
        temp.img = img * c.img;
        return temp;
    }
 
        public Complex divComplex(Complex c){
        Complex temp = new Complex();
        temp.real = real / c.real;
        temp.img = img / c.img;
        return temp;
    }
        
    
}

public class ComplexNumber {
    public static void main(String[] args){
        Complex c1 = new Complex(3, -4);
        Complex c2 = new Complex(8, 3);
        System.out.println("Complex c1");
        c1.diplay();
        System.out.println("Complex c2");
        c2.diplay();
        Complex c3 = c1.addComplex(c2);
        System.out.println("Complex Addition is: ");
        c3.diplay();
        
        Complex c4 = c1.subComplex(c2);
        System.out.println("Complex Substration is: ");
        c4.diplay();

        Complex c5 = c1.mulComplex(c2);
        System.out.println("Complex Multiplication is: ");
        c5.diplay();        

        Complex c6 = c1.divComplex(c2);
        System.out.println("Complex Division is: ");
        c6.diplay(); 
    }
}
