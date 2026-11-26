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

class Box1{
    double width;
    double height;
    double depth;
}
public class BoxTest {
    public static void main(String[] args)
    {
        Box1 bx = new Box1();
        bx.width = 17;
        bx.height = 14;
        bx.depth = 1;
        double v = bx.width*bx.height*bx.depth;
        System.out.println("Volume of the box: "+v);
    }
    
}
