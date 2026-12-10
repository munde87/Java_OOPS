/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.INTERFACE;

/**
 *
 * @author Dell
 */
interface Drawable{    
void draw();    
static int cube(int x){return x*x*x;}    
}    
class Rectangle1 implements Drawable{    
public void draw(){System.out.println("drawing rectangle");} 
}    
    
class Main{    
public static void main(String args[]){    
Drawable d=new Rectangle1();    
d.draw();    
System.out.println("Cube: "+Drawable.cube(3));    
}}   
