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
class Box1{
    double width;
    double height;
    double depth;
   
    Box1(){
        
    }
    Box1(double width, double height, double depth){
    this.width = width;
    this.height = height;
    this.depth = depth;
    }
    Box1(double len){
        width = height = depth = len;
    }
    Box1(Box1 ob){
        width = ob.width;
        height = ob.height;
        depth = ob.depth;
    }
    public double getvolume(){
        double v = width*height*depth;
        return v;
    }
}


public class MultipleConstructorTest {
    public static void main(String[] args){
    Box1 box1 = new Box1();
    Box1 box2 = new Box1(8.0,6.0,4.0);
    Box1 box3 = new Box1(5);
    Box1 box4 =  new Box1(box2);
    System.out.println("volume of box: "+box1.getvolume());
    System.out.println("volume of box: "+box2.getvolume());
    System.out.println("volume of box: "+box3.getvolume());
    System.out.println("volume of box: "+box4.getvolume());
    
    }
}
