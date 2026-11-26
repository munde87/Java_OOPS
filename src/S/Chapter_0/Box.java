/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.Chapter_0;

/**
 *
 * @author Dell
 */
public class Box {
    double width;
    double height;
    double depth;
    
    
    public static void main(String[] args)
    {
        Box ob = new Box();
        ob.width = 2.5;
        ob.height = 5.5;
        ob.depth = 0.2;
        double v = ob.width*ob.height*ob.depth;
        System.out.println("Volume of the box: "+v);
    }
    

}