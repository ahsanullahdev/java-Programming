 
package foocorporationpayrollsystem;
/**
 *
 * @author Ahsan Ullah
 */
public class Manager extends Employee 
{
    private int golfHours;
    public Manager(String name, String id, double base, int hrs, int golfhrs)
    {
        super(name, id, base, hrs);
        this.golfHours = golfhrs;
    }
    public int getTotalWorkedHours()
    {
        return getWorkedHours()+this.golfHours;
    }
    
    public double getManagementBonous()
    {
        double baseWeeklyPay = getTotalWorkedHours() * getBasePay();
        return baseWeeklyPay*0.10;
    }

    @Override
    public double calculateWeeklyPay() 
    {
        return (getTotalWorkedHours()*getBasePay())+getManagementBonous();
         
    }
    @Override
    public String toString()
    {
        return String.format("%20s\n%s%-20s%d\n%-20s%.2f\n%-20s%.2f\n","MANAGER",super.toString(),"Golf Hours", this.golfHours, "Management Bonous", getManagementBonous(),"Total Pay", calculateWeeklyPay());
    }
    
     
    
    
}
