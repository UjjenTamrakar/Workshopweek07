package Labqn2;

public class Main{
    public static void main(String[] args){
        Rectangle r1= new Rectangle();
        
        r1.Length= 10;
        r1.Breadth= 5;
        
        Rectangle r2= new Rectangle();
        
        r2.Length= 20;
        r2.Breadth= 10;
        
        // area of first rectangle
        System.out.println("Area of first rectangle");
        System.out.println("Length: " + r1.Length);
        System.out.println("Breadth: " + r1.Breadth);
        System.out.println("Area: " + (r1.Length*r1.Breadth));
        
        //area of second rectangle
        System.out.println("/nArea of second rectangle");
        System.out.println("Length: " + r2.Length);
        System.out.println("Breadth: " + r2.Breadth);
        System.out.println("Area : " + (r2.Length*r2.Breadth));
        
    }
}
