 
package exception;
 
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Exception 
{
 
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);
        int num=0, denom=0, result=0;
        while(true)
        {
            try
            {
//                System.out.println("Enter first number :");
//                num = input.nextInt();
//                System.out.println("Enter second number :");
//                denom = input.nextInt();
//                result = Division.divide(num, denom);
//                Division.recordStore();
                Division e = new Division();
                e.setAge(-12);
                break;
                
            }
//            catch(IOException ex)
//            {
//                System.out.println("Unable to open file.");
//            }
            catch(InputMismatchException m)
            {
                System.out.println("Invalid Input.");
                input.next();
            }
            catch(ArithmeticException m)
            {
                System.out.println("Numenoter can't be divide by zero.");
            }
//            catch(RuntimeException e)
//            {
//                System.out.println("Enter again");
//            }
//            catch(IlegalAgeException ex)
//            {
//                
//            }
            finally
            {
                input.close();
                System.out.printf("Resutl %d\n",result);
            }
            
        }
    }
    
         
    
}
