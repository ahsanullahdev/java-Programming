/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package payrollsystem;

/**
 *
 * @author Ahsan Ullah
 */
public class Commission extends Employee
{
    private double totalSale;
    private double rate;
    
    public Commission(int id, String name,double sale, double rate)
    {
        super(id, name);
        this.totalSale = sale;
        this.rate = rate;
    }

    @Override
    public double earining() 
    {
        return this.totalSale*this.rate;
         
    }
    @Override
    public String toString()
    {
        return String.format("EmpID : %d\nEmpName : %s\nTotal Sales : %.2f\nPercentage : %.2f",this.empId,this.empName,this.totalSale,this.rate);
    }
    
}
