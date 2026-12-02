/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.overloading;

/**
 *
 * @author Dell
 */
import java.util.Scanner;
import java.util.Arrays;

class Reverse1{
    public void reverse(int num){
        int rev = 0;
        while(num>0){
            int rem = num%10;
            num = num/10;
            rev = rem + rev * 10;
        }
        System.out.println("The reverse of number is: "+rev);
    }
    
    public void reverse(String str){
        String s = "";
        for(int i = str.length()-1; i>=0; i--){
            s =  s + str.charAt(i);
        }
        System.out.println("The reverse of String is: "+s);
    }
    
    public void reverse(int[] a){
        int[] b = new int[a.length];
        int index = 0;
        for(int i = a.length-1; i>=0; i--){
            b[index++] = a[i];
        }
        System.out.println("Revserse of array "+Arrays.toString(a)+ " is: "+Arrays.toString(b));
    }
    
    public void reverse(String[] a){
        for(int i = a.length-1; i>=0; i--){
            System.out.println("the rev is: "+a[i]);
        }
    }
}

public class Reverse {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Reverse1 r = new Reverse1();
        System.out.print("please enter the any number: ");
        int num = sc.nextInt();
        r.reverse(num);
        System.out.print("please enter the any string: ");
        String str = sc.next();
        r.reverse(str);
        System.out.print("please enter the any array: ");
        int a = sc.nextInt();
        r.reverse(a);
        System.out.print("please enter the any array String: ");
        String as = sc.next();
        r.reverse(as);
    }
}
