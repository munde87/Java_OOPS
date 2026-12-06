package S.dynamicRequirment;


import java.util.Scanner;

class Vehicle {

    public double getCarMileage(double d, double f) {
        double mil = d / f;
        return mil;
    }

    public double getBikeMileage(double d, double f) {
        double mil = d / f;
        return mil;
    }

    public double getTravelCost(double d, double r) {
        double cost = d * r;
        return cost;
    }
}

public class VehicleMilage {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Vehicle v = new Vehicle();

        System.out.print("Enter car distance: ");
        double cd = sc.nextDouble();

        System.out.print("Enter car fuel: ");
        double cf = sc.nextDouble();

        System.out.println("Car Mileage: " + v.getCarMileage(cd, cf) + " KM/L");

        
        System.out.print("Enter bike distance: ");
        double bd = sc.nextDouble();

        System.out.print("Enter bike fuel: ");
        double bf = sc.nextDouble();

        System.out.println("Bike Mileage: " + v.getBikeMileage(bd, bf) + " KM/L");

        System.out.print("Enter travel distance: ");
        double d = sc.nextDouble();

        System.out.print("Enter cost per km: ");
        double r = sc.nextDouble();

        System.out.println("Travel Cost: " + v.getTravelCost(d, r));

    }
}
