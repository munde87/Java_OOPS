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
class Box{
    double width;
    double height;
    double depth;
    
    Box(){
        
    }
    
    Box(double w, double h, double d){
        width = w;
        height = h;
        depth = d;
    }
    
    Box(double len){
        width = height = depth = len;
    }
    
    Box(Box b){
        width = b.width;
        height = b.height;
        depth = b.depth;
                
    }
    
    public double getVolume(){
        double v = width*height*depth;
        return v;
    }
}

class Boxweight extends Box{
    double weight;
    Boxweight(){
        
    }
    
    Boxweight(double w, double h, double d, double wt){
        width = w;
        height = h;
        depth = d;
        weight = wt;
    }
    
    Boxweight(double len, double wt){
         width = height = depth = len;
         weight = wt;
    }
    Boxweight(Boxweight b){
         width = b.width;
        height = b.height;
        depth = b.depth;
        weight = b.weight;
    }
    
}

public class ConstructorSingleLevelInheritasnce {
    public static void main(String[] args){
        Boxweight box1 = new Boxweight();
        Boxweight box2 = new Boxweight(8,6,4,10.0);
        Boxweight box3 = new Boxweight(5.0,10.0);
        Boxweight box4 = new Boxweight(box2);
        
        
        System.out.println("volume of box1: "+box1.getVolume()+"and wt: "+box1.weight);
        System.out.println("volume of box2: "+box2.getVolume()+"and wt: "+box2.weight);
        System.out.println("volume of box3: "+box3.getVolume()+"and wt: "+box3.weight);
        System.out.println("volume of box4: "+box4.getVolume()+"and wt: "+box4.weight);
    }
}
