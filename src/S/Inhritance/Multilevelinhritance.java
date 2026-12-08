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
private double width;
private double height;
private double depth;
    
      Box2(Box2 ob) {
        width = ob.width;
        height = ob.height;
        depth = ob.depth;
    }

    Box2(double w, double h, double d) {
        width = w;
        height = h;
        depth = d;
    }

    Box2() {
        width = -1;
        height = -1;
        depth = -1;
    }

    Box2(double len) {
        width = height = depth = len;
    }

    public double getVolume() {
        double v = width * height * depth;
        return v;
    }
}

class BoxWeight2 extends Box2 {
    double weight;

    BoxWeight2(BoxWeight2 ob) {
        super(ob);
        weight = ob.weight;
    }

    BoxWeight2(double w, double h, double d, double wt) {
        super(w, h, d);
        weight = wt;
    }

    BoxWeight2() {
        super();
        weight = -1;
    }

    BoxWeight2(double len, double wt) {
        super(len);
        weight = wt;
    }
}

class Shipment extends BoxWeight2 {
    double cost;

    Shipment(Shipment ob) {
        super(ob);
        cost = ob.cost;
    }

    Shipment(double w, double h, double d, double wt, double c) {
        super(w, h, d, wt);
        cost = c;
    }

    Shipment() {
        super();
        cost = -1;
    }

    Shipment(double len, double m, double c) {
        super(len, m);
        cost = c;
    }
}

class DemoShipment {
    public static void main(String args[]) {
        Shipment s1 = new Shipment(10, 20, 15, 10, 3.41);
        Shipment s2 = new Shipment(2, 3, 4, 0.76, 1.28);
        double vol;

        vol = s1.getVolume();
        System.out.println("Volume of shipment1 is " + vol);
        System.out.println("Weight of shipment1 is " + s1.weight);
        System.out.println("Shipping cost: $" + s1.cost);
        System.out.println("Weight of shipment1 is " + s2.weight);
        System.out.println("Shipping cost: $" + s2.cost);
        
    }
}
