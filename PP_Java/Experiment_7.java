import java.util.Scanner;

class Student
{
    int roll;		// default access specifiers
    protected int Dis;
    protected int DS;
    protected int EEES;
    protected int OOPM;
    protected int Dig;
    
};
// Inherit the class Student into Result
class Result extends Student
{
    private int total;
    private float per;
    public void input()
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Roll: ");
        roll=sc.nextInt();
        sc.nextLine();	
        System.out.print("Enter Dis marks: ");
        Dis=sc.nextInt();
        System.out.print("Enter DS marks ");
        DS=sc.nextInt();
        System.out.print("Enter EEES marks ");
        EEES=sc.nextInt();
        System.out.print("Enter OOPM marks ");
        OOPM=sc.nextInt();
        System.out.print("Enter Dig marks ");
        Dig=sc.nextInt();
    }

    // Creating an instance method to calculate and store total and percentage
    public void calculate()
    {
        total=Dis+DS+EEES+OOPM+Dig;
        per=(total/350.0f)*100;
    }

    void show()
    {
        System.out.println("Roll: " + roll);
        System.out.println("Discrete Structure: " + Dis);
        System.out.println("Data Structure: " + DS);
        System.out.println("EEES: " + EEES);
        System.out.println("OOPM: " + OOPM);
        System.out.println("Digital System: " + Dig);
        System.out.println("Total Marks: " + total);
        System.out.println("Percentage: " + per);
    }
}

public class Experiment_7
{
    public static void main(String args[])
    {
        Result x=new Result();
        x.input();
        x.calculate();
        x.show();
    }
}