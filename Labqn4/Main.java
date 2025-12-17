package Labqn4;

public class Main{
    public static void main(String[] args){
        Laptop l1= new Laptop("Lenovo", 16, 80000.0);

        Laptop l2= new Laptop("Dell", 8, 90000.0);

        Laptop l3= new Laptop("Asus", 24, 130000.0);

        if(l1.RAM > 8){
            System.out.println("Brand: " + l1.Brand);
            System.out.println("RAM: " + l1.RAM);
            System.out.println("Price: " + l1.Price);

        }
        if(l2.RAM > 8){
            System.out.println("Brand: " + l2.Brand);
            System.out.println("RAM: " + l2.RAM);
            System.out.println("Price: " + l2.Price);
        }
        if(l3.RAM > 8){
            System.out.println("Brand: " + l3.Brand);
            System.out.println("RAM: " + l3.RAM);
            System.out.println("Price: " + l3.Price);
        }
        
    }
}
