package Week7;

public class Main{
    public static void main(String[] args){
        //className c4= new className();
        Student s1= new Student();
        Student s2= new Student();
        Student s3= new Student();

        s1.collegeID= "npo1cp4s";
        s1.Name= "Ujjen";
        s1.age= 18;
        s1.study();
        s2.collegeID= "np0cp3a";
        s2.Name= "kaii";
        s2.age= 19;
        s3.collegeID="np01cp4z";
        s3.Name= "Ujjen Tamrakar";
        s3.age= 18;

         System.out.println("\nStudent college ID: " + s1.collegeID + "\nStudent Name: " + s1.Name + "\nStudent age: " + s1.age);
         System.out.println("\nStudent college ID: " + s2.collegeID + "\nStudent Name: " + s2.Name + "\nStudent age: " + s2.age);
         System.out.println("\nStudent college ID: " + s3.collegeID + "\nStudent Name: " + s3.Name + "\nStudent age: " + s3.age);
         
         House h1= new House();
         h1.Gate();
         h1.Houseowner= "Ujjen";
         h1.Housenum= 25;
         h1.Houselocation= "Tokyo";
         h1.HouseModel= "Traditional";
         
         System.out.println("\nHouse Owner: " + h1.Houseowner + "\nHouse Number: " + h1.Housenum + "\nHouse location: " + h1.Houselocation + "\nHouse Model: " + h1.HouseModel);
        
        
    }
}