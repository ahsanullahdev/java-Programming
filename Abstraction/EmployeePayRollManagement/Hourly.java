/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package payrollsystem;

/**
 *
 * @author Ahsan Ullah
 */
public class Hourly extends Employee 
{
    private int hrs;
    private double wage;
    public Hourly(int id, String name, int hr, double wag)
    {
        super(id, name);
        this.hrs = hr;
        this.wage = wag;
        
    }

    @Override
    public double earining()
    {
        double total=0;
         if(hrs<=40)
         {
            total = wage*hrs; 
         }
         else if(hrs>40)
         {
             total = wage*40 + (hrs-40)*wage*1.5;
         }
         return total;
    }
    @Override
    public String toString()
    {
       return String.format("Emp ID : %d\nEmpName : %s\nHours : %d\nWage : %.2f",this.empId,this.empName,this.hrs,this.wage);  
    }
    
    
}
