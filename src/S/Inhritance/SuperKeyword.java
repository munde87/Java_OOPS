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
class Box1{
    double width;
    double height;
    double depth;
    
    Box1(){
        
    }
    
    Box1(double w, double h, double d){
        width = w;
        height = h;
        depth = d;
    }
    
    Box1(double len){
        width = height = depth = len;
    }
    
    Box1(Box1 b){
        width = b.width;
        height = b.height;
        depth = b.depth;
                
    }
    
    public double getVolume(){
        double v = width*height*depth;
        return v;
    }
}

class Boxweight1 extends Box1{
    double weight;
    Boxweight1(){
        super();
        
    }
    
    Boxweight1(double w, double h, double d, double wt){
       super(w,h,d);
        weight = wt;
    }
    
    Boxweight1(double len, double wt){
         super(len);
         weight = wt;
    }
    Boxweight1(Boxweight1 b){
        super(b);
        weight = b.weight;
    }
    
}




public class SuperKeyword {
        public static void main(String[] args){
        Boxweight1 box1 = new Boxweight1();
        Boxweight1 box2 = new Boxweight1(8,6,4,10.0);
        Boxweight1 box3 = new Boxweight1(5.0,10.0);
        Boxweight1 box4 = new Boxweight1(box2);
        
        
        System.out.println("volume of box1: "+box1.getVolume()+"and wt: "+box1.weight);
        System.out.println("volume of box2: "+box2.getVolume()+"and wt: "+box2.weight);
        System.out.println("volume of box3: "+box3.getVolume()+"and wt: "+box3.weight);
        System.out.println("volume of box4: "+box4.getVolume()+"and wt: "+box4.weight);
    }
}
