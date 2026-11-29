 
package employpayroll;
 
public class FullTimeEmloyee extends Employe
{
    private double monthlySalary;
    private double bonous;
    
    public FullTimeEmloyee(int id, String name, String dep, double salary, double bonous)
    {
        super(id, name, dep);
        this.monthlySalary = salary;
        this.bonous = salary*bonous;
    }
//    @Override
//    public String toString()
//    {
//        return 
//    }
    @Override
    public double calculateSalary()
    {
        return this.monthlySalary+this.bonous;
    }
    
    @Override
    public void displayDetails()
    {
        super.displayDetails();
        System.out.printf("Salary : %.2f\n",this.monthlySalary);
        System.out.printf("Bonouts : %.2f\n",this.bonous);
         
    }
   
}
