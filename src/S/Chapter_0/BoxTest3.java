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
class Box3{
    double width;
    double height;
    double depth;
    public void setDim(double w, double h, double d)
    {
        width = w;
        height = h;
        depth = d;
    }
    public double getVolume()
    {
        double v = width*height*depth;
        return v;
    }
}
public class BoxTest3 {
    public static void main(String[] args)
    {
        Box3 ob = new Box3();
        ob.setDim(20.0, 10.0, 5.0);
        double v = ob.getVolume();
        System.out.println("Volume of the box: "+v);
    }
    
}
