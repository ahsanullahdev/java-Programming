 
package foocorporationpayrollsystem;
import java.util.AbstractList;
import java.util.ArrayList;
/**
 *
 * @author Ahsan Ullah
 */
public class FooCorporationpayRollSystem 
{
 
    public static void main(String[] args) 
    {
         ArrayList<Employee> emp = new ArrayList();
         Employee[] ref = new Employee[2];
         ref[0] = new Manager("Ahsan Ullah", "SP26-BCS-036", 1500.0, 12, 5);
         emp.add(ref[0]);
         ref[1] = new Engineer("Fahad Khan", "SP26-BCS-031", 1500.0, 12, 7);
         emp.add(ref[1]);
         for(int i=0;i<ref.length;i++)
         {
             System.out.println("--------------------------------");
             System.out.printf("%s",ref[i]);
             System.out.println("");
         }
         System.out.println("--------------------------------");
         System.out.printf("Total Employee : %d\n",emp.size());
         
                 
    }
    
}
