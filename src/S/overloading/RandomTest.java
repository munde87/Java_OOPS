/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.overloading;

/**
 *
 * @author Dell
 */
import java.util.Random;
public class RandomTest {
    public static void main(String[] args){
        Random random = new Random();
        int r1 = random.nextInt();
        System.out.println("Array pseudorandom number: " +r1);
        r1 = random.nextInt(899999) + 100000;
        System.out.println("6 didgit random number: " +r1);
    }
}


