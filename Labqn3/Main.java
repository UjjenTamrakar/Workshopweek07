package Labqn3;

public class Main{
    public static void main(String[] args){
        Employee e1= new Employee();
        
        e1.EmployeeID="E0pr4567";
        e1.Name="Johan Libert";
        e1.Salary= 45000.0;
        
        Employee e2= new Employee();
        
        e2.EmployeeID="E0pr3467";
        e2.Name="James Smith";
        e2.Salary= 50000.0;
        
        Employee e3= new Employee();
        
        e3.EmployeeID="E0pr2890";
        e3.Name="William Johnson";
        e3.Salary= 40000.0;
        
        System.out.println("Employee 1: ");
        System.out.println("EmployeeID: " + e1.EmployeeID);
        System.out.println("Name: " + e1.Name);
        System.out.println("Salary: " + e1.Salary);
        
        System.out.println("Employee 2: ");
        System.out.println("EmployeeID: " + e2.EmployeeID);
        System.out.println("Name: " + e2.Name);
        System.out.println("Salary: " + e2.Salary);
        
        System.out.println("Employee 3: ");
        System.out.println("EmployeeID: " + e3.EmployeeID);
        System.out.println("Name: " + e3.Name);
        System.out.println("Salary: " + e3.Salary);
        
        Employee highest= e2;
        
        if(e1.Salary > highest.Salary){
            highest= e1;
        }
        
        if(e3.Salary > highest.Salary){
            highest= e2;
            
        }
        
        System.out.println("\nHighest Salary: ");
        System.out.println("EmployeeID: " + highest.EmployeeID);
        System.out.println("Name: " + highest.Name);
        System.out.println("Salary: " + highest.Salary);
        
    }
    
}
