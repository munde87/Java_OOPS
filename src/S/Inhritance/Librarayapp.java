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


class Book {
    String title;
    String author;

    void setBook(String title, String author) {
        this.title = title;
        this.author = author;
    }

    void showBook() {
        System.out.println("Book: " + title + " by " + author);
    }
}

class IssuedBook extends Book {
    int days;

    void setDays(int days) {
        this.days = days;
    }

    void showIssueDetails() {
        showBook();
        System.out.println("Issued for: " + days + " days");
    }
}



public class Librarayapp {
     public static void main(String[] args) {
        IssuedBook b = new IssuedBook();
        b.setBook("Java Basics", "James");
        b.setDays(7);
        b.showIssueDetails();
    } 
}
