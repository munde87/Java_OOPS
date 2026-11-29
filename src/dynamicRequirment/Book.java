/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dynamicRequirment;

/**
 *
 * @author Dell
 */import java.util.Scanner;

class Books{
    String author, title,publisher;
    int stock; double price;
    
    Books(String author, String title, String publisher, double price, int stock){
        this.author = author;
        this.title = title;
        this.publisher = publisher;
        this.price = price;
        this.stock = stock;
    }
    
    public void display(){
        System.out.println("The title of Book is: "+title);
        System.out.println("The Author of book is: "+author);
        System.out.println("The Publisher of book is: "+publisher);
        System.out.println("The Price of book is: "+price);
    }
    
}


public class Book {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Books[] book = new Books[6];
        
        book[0] = new Books("Francesc Miralles", "Ikigai", "Penguin Books", 299, 50);
        book[1] = new Books("James Gosling", "Java Programming", "McGraw Hill", 500, 40);
        book[2] = new Books("James Clear", "Atomic Habbit", "Penguin Books", 399, 20);
        book[3] = new Books("Robert Kiyosaki", "Rich Dad Poor Dad", "Plata Publishing", 299, 8);
        book[4] = new Books("Dennis Ritchie", "C Programming", "McGraw Hill", 400, 10);
        book[5] = new Books("R.S Salaria", "Data Structure", "Khanna Publishers", 450, 10);
        
        while(true){
            System.out.println("!!!WELCOME TO FORVEN BOOK STORE!!!");
            System.out.print("Please enter the Book title: ");
            String title = sc.nextLine();
           
            System.out.print("Please enter the book author: ");
            String author = sc.nextLine();
            
            boolean isFound = false;
            
            for(int i = 0; i < book.length; i++){
                if(title.equalsIgnoreCase(book[i].title) && author.equalsIgnoreCase(book[i].author)){
                    isFound = true;
                    book[i].display();
                    System.out.print("Please enter no of copies required: ");
                    int num = sc.nextInt();
                    sc.nextLine();
                    if(num <= book[i].stock){
                        double pr = num * book[i].price;
                        book[i].stock = -num;
                        System.out.println("Your total for "+num+ " Copies is: "+pr);
                    }
                    else{
                        System.out.print("Required copies not avaliable");
                    }
                }

            }
            if(!isFound){
                    System.out.print("Sorry this Book is not Avaliable, Try next Time");
            }
        }
    }
}
