/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package payrollsystem;

/**
 *
 * @author Ahsan Ullah
 */
public class Salaried extends Employee{
    private double salary;
    public Salaried(int id, String name, double salary)
    {
        super(id, name);
        this.salary = salary;
                
    }

    @Override
    public double earining() {
        return this.salary;
    }
    @Override
    public String toString()
    {
         
        return String.format("Emp ID : %d\nEmpName : %s",this.empId,this.empName);
    }
    
}
