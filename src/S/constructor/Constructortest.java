/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.constructor;

/**
 *
 * @author Dell
 */

class Box{
    double width;
    double height;
    double depth;
    
    Box(double width, double height, double depth){
        this.width = width;
        this.height = height;
        this.depth = depth;
    }
    public double getvolume(){
        double v = width*height*depth;
        return v;
    }
}
public class Constructortest {
    public static void main(String[] args){
        Box box = new Box(8.0,6.0,4.0);
        System.out.print("volume of box: "+box.getvolume());
    }
    
}
