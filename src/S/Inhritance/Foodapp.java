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


class Order {
    int ordId;
    double Price;

    void setOrderDetails(int ordId, double Price) {
        this.ordId = ordId;
        this.Price = Price;
    }

    void showOrder() {
        System.out.println("Order ID: " + ordId + "\nFood Price: " + Price);
    }
}

class ExpressOrder extends Order {
    double deliveryCharge;

    void setDeliveryCharge(double deliveryCharge) {
        this.deliveryCharge = deliveryCharge;
    }

    void calculateBill() {
        double total = Price + deliveryCharge;
        System.out.println("Total Bill with Express Delivery: " + total);
    }
}



public class Foodapp {
      public static void main(String[] args) {
        ExpressOrder order = new ExpressOrder();
        order.setOrderDetails(101, 350);
        order.setDeliveryCharge(50);

        order.showOrder();
        order.calculateBill();
    }
}
