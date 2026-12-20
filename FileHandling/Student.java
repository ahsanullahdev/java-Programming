 
package filehandling;
import java.io.Serializable;
import java.util.Scanner;
 
public class Student implements Serializable
{
    private int studentId;
    private String studentName;
    private double studentGPA;
    public Student(){}
    public Student(int id, String name, double gpa)
    {
        this.studentId = id;
        this.studentName = name;
        this.studentGPA = gpa;
    }
    public void setId(int id)
    {
        this.studentId = id;
    }
    public void setName(String id)
    {
        this.studentName = id;
    }
    public void setGPA(double id)
    {
        this.studentGPA = id;
    }
    public String getName()
    {
        return this.studentName;
    }
    public int getId()
    {
        return this.studentId;
    }
    public double getGPA()
    {
        return this.studentGPA;
    }
    public void inputData()
    {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter Student ID :");
        this.studentId = input.nextInt();
        input.nextLine();
        System.out.println("Enter Student Name :");
        this.studentName = input.nextLine();
        System.out.println("Enter Student GPA :");
        this.studentGPA = input.nextDouble();
    }
    @Override
    public String toString()
    {
        return String.format("%d,%s,%f\n",this.studentId, this.studentName, this.studentGPA);
    }
    
}
