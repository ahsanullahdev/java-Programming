 
package payrollsystem;
 
public class PayRollSystem 
{
 
    public static void main(String[] args) 
    {
//         Salaried emp1 = new Salaried(123, "Ahsan Ullah", 500000.0);
//         System.out.printf("%s\n",emp1);
//         System.out.printf("Earning %.2f\n",emp1.earining());
//         Hourly emp2 = new Hourly(456, "Fahad Khan", 48, 10000.0);
//         System.out.printf("%s",emp2);
//         System.out.printf("Earning %.2f\n",emp2.earining());
//         Commission emp3 = new Commission(234, "Hassan", 150000.00, .02);
//         System.out.printf("%s",emp3);
//         System.out.printf("Earning %.2f\n",emp3.earining());
//         BaseCommission emp4 = new BaseCommission(456, "Muraid", 150000.0, .4, 12000.0);
//         System.out.printf("%s",emp4);
//         System.out.printf("Earning %.2f\n",emp4.earining());
        Employee[] emp = new Employee[4];
        emp[0] = new Salaried(123, "Ahsan Ullah", 500000.0);
        emp[1] = new Hourly(456, "Fahad Khan", 48, 10000.0);
        emp[2] = new Commission(234, "Hassan", 150000.00, .02);
        emp[3] = new BaseCommission(456, "Muraid", 150000.0, .4, 12000.0);
        
        for(int i=0;i<emp.length;i++)
        {
            if(emp[i] instanceof BaseCommission)
            {
               BaseCommission ref = (BaseCommission)emp[i];
               ref.setBaseSalary(ref.getBaseSalary()*1.5);
            }
            System.out.printf("%s",emp[i]);
            System.out.println("");
            System.out.printf("Earining : %.2f",emp[i].earining());
            System.out.println("\n");
        }
        
    }
    
}
