 
package foocorporationpayrollsystem;
/**
 *
 * @author Ahsan Ullah
 */
public abstract class Employee 
{
    private String empName;
    private String empId;
    private double basePay;
    private int workedHours;

    public Employee(String empName, String empId, double base, int hours) {
        this.empName = empName;
        this.empId = empId;
        this.basePay = base;
        this.workedHours = hours;
        
    }
    
    public void setEmpName(String name)
    {
        this.empName = name;
    }
    public void setEmpId(String id)
    {
        this.empName = id;
    }
    public void setBasePay(double base)
    {
        this.basePay = base;
    }
    public void setWorkedHour(int hrs)
    {
        this.workedHours = hrs;
    }
    
    
    public String getEmpName()
    {
        return this.empName;
    }
    public String getEmpId()
    {
        return this.empId;
    }
    public double getBasePay()
    {
        return this.basePay;
    }
    public int getWorkedHours()
    {
        return this.workedHours;
    }
    
    public abstract double calculateWeeklyPay();
    @Override
    public String toString()
    {
        return String.format("%-20s%s\n%-20s%s\n%-20s%.2f\n%-20s%d\n","Name", this.empName,"ID", this.empId,"Basic Pay",this.basePay,"Worked Hours",this.workedHours);
    }
    
    
}
