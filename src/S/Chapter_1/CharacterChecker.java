/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.Chapter_1;

/**
 *
 * @author Dell
 */
import java.util.Scanner;

class Character{
    char ch;
    
    Character(char ch){
        this.ch = ch;
    }
    
     public void getCharacter() {
        if (ch >= 65 && ch <= 90) {
            System.out.println("The entered character '" + ch + "' is a Capital Letter.");
        } 
        else if (ch >= 97 && ch <= 122) {
            System.out.println("The entered character '" + ch + "' is a Small Case Letter.");
        } 
        else if (ch >= 48 && ch <= 57) {
            System.out.println("The entered character '" + ch + "' is a Digit.");
        } 
        else if ((ch >= 0 && ch <= 47) || (ch >= 58 && ch <= 64) || 
                 (ch >= 91 && ch <= 96) || (ch >= 123 && ch <= 127)) {
            System.out.println("The entered character '" + ch + "' is a Special Symbol.");
        } 
        else {
            System.out.println("Invalid or extended ASCII character.");
        }
     }
    
}

public class CharacterChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Please enter the character: ");
        char ch = sc.next().charAt(0);
        
        Character c = new Character(ch);
        c.getCharacter();
        
     
    }
}