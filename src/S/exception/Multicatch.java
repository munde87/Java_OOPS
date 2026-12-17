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
public class Multicatch {
    public static void main(String[] args){
        try{
            String str = null;
            System.out.println("Length: "+str.length());
            String s1 = "1234A";
                    Integer.parseInt(s1);
                     System.out.println(s1);
                    
        }
        catch(NullPointerException ex){
            System.out.println("Ex: "+ex);
        } catch(NumberFormatException ex){
            System.out.println("Ex: "+ex);
        }
        catch(Exception ex2){
            System.out.println("Ex: "+ex2);
    }
    }
}
