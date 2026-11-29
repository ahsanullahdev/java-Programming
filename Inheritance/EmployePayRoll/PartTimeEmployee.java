 
package employpayroll;
 
public class PartTimeEmployee extends Employe
{
    private int hoursWorked;
    private double hourlyRate;
    
    public PartTimeEmployee(int id, String name, String dep, int hrs, double rate)
    {
        super(id, name, dep);
        this.hourlyRate = rate;
        this.hoursWorked =hrs;
    }
    @Override
    public double calculateSalary()
    {
        return this.hoursWorked*this.hourlyRate;
    }
    @Override
    public void displayDetails()
    {
        super.displayDetails();
        System.out.printf("Total Hours : %d\n",this.hoursWorked);
        System.out.printf("Rate : %.2f\n",this.hourlyRate);
    }
}
