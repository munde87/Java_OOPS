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
//object reference

 class PassByobject {
    int a, b;
    PassByobject(int a, int b){
        this.a = a;
        this.b = a;
    }
    public boolean equals(PassByobject o){ //object reference
        if(o.a == a && o.b == b){
            return true;
        }
        else 
            return false;
    }
 }


public class Test{
    public static void main(String[] args){
        PassByobject ob1 = new PassByobject(100, 22);
        PassByobject ob2 = new PassByobject(100, 22);
        PassByobject ob3 = new PassByobject(-1, -1);
        
        boolean b = ob1.equals(ob2);
        System.out.println("ob1 == ob2" +b);
        
        boolean a = ob1.equals(ob3);
        System.out.println("ob1 == ob3" +a);

    }
}
