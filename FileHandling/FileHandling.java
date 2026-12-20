 
package filehandling;
 
import java.io.IOException;
import java.util.Scanner;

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
              //FileHandlingB f0 = new FileHandlingB();
              //f0.storeRecord();
              //f0.readRecord();
              //Nio2 nio = new Nio2();
              //nio.storeData(); 
              //nio.readData();
                //FileHandling5 f1 = new FileHandling5();
                //f1.storeData();
                //f1.readData();
                //FileHandling6 f = new FileHandling6();
                //f.storeData();
                //f.readData();
                Scanner input = new Scanner(System.in);
                Array obj = new Array();
                obj.loadData();
                while(true)
                {
                    System.out.println("1) Add Student\n2) View Students\n3) Update Data\n4) Delete Student\n5) Exit\n   Enter Option : ");
                    int op = input.nextInt();
                    if(op==1)
                    {
                       obj.addStudent();
                    }
                    else
                    if(op==2)
                        {
                            obj.readData();
                        }
                    else
                    if(op==3)
                    {
                        obj.updateRecord();
                    }
                    else
                    if(op==4)
                    {
                        obj.deleteRecord();
                    }
                    else
                    if(op==5)
                    {
                        obj.savaData();
                        break;
                    }
                }
            }
            catch(IOException ex)
            {
                System.out.println("Unable to open file..");
            }
    }
    
}
