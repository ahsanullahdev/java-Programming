 
package employpayroll;
 
public class EmployPayRoll {
 
    public static void main(String[] args) 
    {
        FullTimeEmloyee em1 = new FullTimeEmloyee(523,  "Ahsan Ullah",  "Computer Science",  3000000.0,  .05);
        em1.displayDetails();
        System.out.printf("Total Salary %.2f\n",em1.calculateSalary());
     
    }
    
}
