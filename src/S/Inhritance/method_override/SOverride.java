/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.Inhritance.method_override;

/**
 *
 * @author Dell
 */



class A{
    public void show(){
        System.out.println("Inside show() class A");
    }
}

class B extends A{
    public void show(){
        System.out.println("Inside show() class B");
    }
}


class C extends A{
    public void show(){
        System.out.println("Inside show() class c");
    }  
}

class D extends A{
    public void show(){
        System.out.println("Inside show() class D");
    }
}

public class SOverride {
    public static void main(String[] args){
        A a = new A();
        B b = new B();
        C c = new C();
        D d = new D();
        
        
        A ref;
        ref = a;
        ref.show();
        
        ref = b;
        ref.show();
        
        ref = c;
        ref.show();
        
        
        ref = d;
        ref.show();
       
       /*a.show();
       b.show();
       c.show();
       d.show();*/
       
       
    }
}


