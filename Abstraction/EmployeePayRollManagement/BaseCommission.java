/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package payrollsystem;

/**
 *
 * @author Ahsan Ullah
 */
public class BaseCommission extends Commission 
{
   private double basicSalary;
   public BaseCommission(int id, String name, double sale, double per, double salary)
   {
       super(id, name, sale, per);
        
   }
   public void setBaseSalary(double salary)
   {
       this.basicSalary = salary;
   }
   public double getBaseSalary()
   {
       return this.basicSalary;
   }

    @Override
    public double earining() {
        return super.earining()+this.basicSalary;
    }
    
    @Override
    public String toString()
    {
       return String.format("%sBasic Salary : %.2f",super.toString(),this.basicSalary);
    }
   
}
