 
package filehandling;
 
import java.io.IOException;

public class FileHandling 
{
 
    public static void main(String[] args) 
    {
       
           //FileHandling1 f1 = new FileHandling1();
//           Student s1 = new Student(829, "Ahsan Ullah", 2.68);
           // f1.recordStore();
            //f1.readRecord();
            
            
            
            try
            {
              FileHandlingB f0 = new FileHandlingB();
              //f0.storeRecord();
              f0.readRecord();
            }
            catch(IOException ex)
            {
                System.out.println("Unable to open file..");
            }
    }
    
}
