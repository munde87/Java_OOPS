/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.Inhritance;

/**
 *
 * @author Dell
 */
class A{
    int i;
    private int j;
    
    void setij(int x, int y){
        i = x;
        j = y;
    }
    
    int getj(){  //used getter because j is private 
        return j;
    }
}

class B extends A{
    int total;
    void sum(){
        total = i + getj(); 
    }
}


class Access {
    public static void main(String[] args){
        B SubOb = new B();
        
        SubOb.setij(10, 20);
        
        SubOb.sum();
       System.out.println("Total is " + SubOb.total);
    }
}
