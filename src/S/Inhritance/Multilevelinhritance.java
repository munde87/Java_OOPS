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
class Box2{
    double width;
    double height;
    double depth;
    
    Box2(){
        
    }
    
    Box2(double w, double h, double d){
        width = w;
        height = h;
        depth = d;
    }
    
    Box2(double len){
        width = height = depth = len;
    }
    
    Box2(Box2 b){
        width = b.width;
        height = b.height;
        depth = b.depth;
                
    }
    
    public double getVolume(){
        double v = width*height*depth;
        return v;
    }
}

class Boxweight2 extends Box2{
     double weight;
    Boxweight2(){
        super();
        
    }
    
    Boxweight2(double w, double h, double d, double wt){
       super(w,h,d);
        weight = wt;
    }
    
    Boxweight2(double len, double wt){
         super(len);
         weight = wt;
    }
    Boxweight2(Boxweight2 b){
        super(b);
        weight = b.weight;
    }
}

class Shipment extends Boxweight2{
    double cost;
    
        Shipment(){
        super();
        
    }
    
    Shipment(double w, double h, double d, double wt, double c){
       super(w,h,d, wt);
        cost = c;
    }
    
    Shipment(double len, double wt, double c){
         super(len, wt);
         cost = c;
    }
    Shipment(Shipment b){
        super(b);
        cost = b.cost;
    }
    
    
}

public class Multilevelinhritance {
        public static void main(String[] args){
        Shipment s = new Shipment();
        Shipment s2 = new Shipment(8,6,4,10.0,5);
        Shipment s3 = new Shipment(5.0,10.0,6);
        Shipment s4 = new Shipment(s2);
        
        
        System.out.println("volume of box1: "+s.getVolume()+"and wt: "+s.weight);
        System.out.println("volume of box2: "+s2.getVolume()+"and wt: "+s2.weight);
        System.out.println("volume of box3: "+s3.getVolume()+"and wt: "+s3.weight);
        System.out.println("volume of box4: "+s4.getVolume()+"and wt: "+s4.weight);
    }
}
