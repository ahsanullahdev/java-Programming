 package foocorporationpayrollsystem;

/**
 *
 * @author Ahsan Ullah
 */
public class Engineer extends Employee
{
    private int trafficHours;
    
    public Engineer(String name, String id, double base, int hrs, int thrs)
    {
        super(name, id, base, hrs);
        this.trafficHours = thrs;
    }
    
    public int getTotalHours()
    {
        return getWorkedHours()+this.trafficHours;
    }
    public double EngineerAllowance()
    {
        return (getTotalHours()*getBasePay())*0.05;
    }

    @Override
    public double calculateWeeklyPay() 
    {
         return (getTotalHours()*getBasePay()) + EngineerAllowance();
    }
    @Override
    public String toString()
    {
        return String.format("%20s\n%s%-20s%d\n%-20s%.2f\n%-20s%.2f\n","ENGINEER",super.toString(),"Traffic Hours", this.trafficHours,"Allowance", EngineerAllowance(),"Total Pay", calculateWeeklyPay());
    }
    
}
