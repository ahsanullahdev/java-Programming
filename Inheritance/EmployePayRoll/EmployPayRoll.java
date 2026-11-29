 
package employpayroll;
 
public class EmployPayRoll {
 
    public static void main(String[] args) 
    {
        FullTimeEmloyee em1 = new FullTimeEmloyee(523,  "Ahsan Ullah",  "Computer Science",  3000000.0,  .05);
        em1.displayDetails();
        System.out.printf("Total Salary %.2f\n\n",em1.calculateSalary());
        PartTimeEmployee em2 = new PartTimeEmployee(900, "Fahad Khan",  "Computer Science", 5, 1000);
        em2.displayDetails();
        System.out.printf("Total Salary %.2f\n\n",em2.calculateSalary());
        System.out.printf("Total Emloyes : %d\n",Employe.totelEmployee);
     
    }
    
}
