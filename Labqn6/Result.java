package Labqn6;

public class Result{
    double subject1;
    double subject2;
    double subject3;

    Result(double subject1, double subject2, double subject3){
        this.subject1= subject1;
        this.subject2= subject2;
        this.subject3= subject3;
    }

    double TotalMarks(){
        return subject1+subject2+subject3;
    }

    double TotalPercentage(){
        return (TotalMarks()/300)*100;
    }       

    void Display(){
            System.out.println("Subject 1: " + subject1);
            System.out.println("Subject 2: " + subject2);
            System.out.println("Subject 3: " + subject3);
            System.out.println("Total Marks: " + TotalMarks());
            System.out.println("Total Percentage: " + TotalPercentage());
    }
    
}
