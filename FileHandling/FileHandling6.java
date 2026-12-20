package filehandling;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import java.io.File;
public class FileHandling6 
{
 public void storeData() throws IOException
 {
     File file = new File("rec5.txt");
     FileOutputStream fos = new FileOutputStream("rec5.txt",true);
     ObjectOutputStream oos = null;
     if(file.length()==0)
     {
         oos = new ObjectOutputStream(fos);
     }
     else
     {
         oos = new ObjectOutputStreamWOH(fos);
     }
     
     Student temp = new Student();
     temp.inputData();
     oos.writeObject(temp);
     oos.close();
     fos.close();
     
     
 }
 public void readData() throws IOException
 {
     FileInputStream fis = new FileInputStream("rec5.txt");
     ObjectInputStream ois = new ObjectInputStream(fis);
     while(true)
     {
         try
         {
             Student data = (Student) ois.readObject();
             System.out.println(data);
         }
         catch(ClassNotFoundException ex)
         {
             System.out.println("Class not found !");
         }
         catch(EOFException ex)
         {
             System.out.println("RECORD READED.......");
             break;
         }
     }
     
     
 }
}
