/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.exception;

/**
 *
 * @author Dell
 */
public class HandleArrayInedxOutOfBoundEx {
    public static void main(String[] args){
        try{
            int[] c = {1};
            c[50] = 100;
        } catch(ArrayIndexOutOfBoundsException ex){
            System.out.println("Ex: "+ex);
        }
    }
}
