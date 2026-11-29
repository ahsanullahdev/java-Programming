 
package employpayroll; 
public class Employe 
{
    protected int empId;
    protected String empName;
    protected String department;
    protected static int totelEmployee;
    
    public Employe(int id, String name, String dep)
    {
        this.empId = id;
        this.empName = name;
        this.department = dep;
        totelEmployee++;
    }
    
    public double calculateSalary()
    {
        return 0.0;
    }
    
    public void displayDetails()
    {
        System.out.printf("ID : %d\n",this.empId);
        System.out.printf("Name : %s\n",this.empName);
        System.out.printf("Department : %s\n",this.department);
    }
    
    
}