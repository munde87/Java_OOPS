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
//object return

class Testob{
    int a;
    Testob(int x){
        a = x;
    }
        public Testob incrBy(){
           Testob temp = new Testob(a+10); //object return
           return temp;
        
    }
}

public class RetOb {
    public static void main(String[] args){
        Testob ob = new Testob(2);
        Testob ob1 = ob.incrBy();
        System.out.println("ob.a: "+ob.a+"\nob1.a: "+ob1.a);
        ob1 = ob1.incrBy();
        System.out.println("ob.a: "+ob.a+ "\nob1.a: "+ob1.a);

    }
}
