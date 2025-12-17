package Labqn1;

public class main{
    public static void main(String[] args){
        
        Book b1= new Book();
        
        b1.Title="Atomic Habits";
        b1.Author="James Clear";
        b1.Price= 1200.0;
        
        Book b2= new Book();
        
        b2.Title="One Piece";
        b2.Author="Eiichiro Oda";
        b2.Price= 1500.0;
        
        // details of first book
        System.out.println("\nDetails of book 1: ");
        System.out.println("Title: " + b1.Title);
        System.out.println("Author: " + b1.Author);
        System.out.println("Price: " + b1.Price);
        
        // details of second book
        System.out.println("Details of book 2: ");
        System.out.println("Title: " + b2.Title);
        System.out.println("Author: " + b2.Author);
        System.out.println("Price: " + b2.Price);
        
        
    }
}
