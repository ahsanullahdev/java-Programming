 
package payrollsystem;
 
public abstract class Employee 
{
    protected int empId;
    protected String empName;
    protected static int totalNo;
    public Employee(int id, String name)
    {
        this.empId = id;
        this.empName = name;
        totalNo++;
    }
    public abstract double earining();
            
    
}
