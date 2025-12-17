package Labqn5;

public class Main{
    public static void main(String[] args){
        Mobile m1= new Mobile("Motorolla",25000.0);
        Mobile m2= new Mobile("Samsung",14500.0);
        Mobile m3= new Mobile("ROG", 30000.0);
        m1.isAffordable();
        m2.isAffordable();
        m3.isAffordable();
    }
}
