 
package filehandling;
import java.io.File;
import java.util.ArrayList;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;
 
public class Array 
{
    Scanner input = new Scanner(System.in);
    ArrayList<Student> list = new ArrayList<>();
    public void loadData() throws IOException
    {
        File f = new File("student.dat");
        if(f.exists())
        {
            try
            {
            FileInputStream file = new FileInputStream("student.dat");
            ObjectInputStream obj = new ObjectInputStream(file);
            list = ((ArrayList<Student>)obj.readObject());
            obj.close();
            file.close();
            }
            catch(ClassNotFoundException ex)
            {
                System.out.println("Class not founded.");
            }
        }
    }
    public void readData() throws IOException
    {
        for(int i=0; i<list.size(); i++)
        {
            System.out.println(this.list.get(i));
        }
        System.out.printf("Total Students : %d\n",list.size());
    }
    public void addStudent()
    {
        Student std = new Student();
        std.inputData();
        list.add(std);
        System.out.println("Student Added...");
    }
    public void savaData() throws IOException
    {
        FileOutputStream file = new FileOutputStream("student.dat");
        ObjectOutputStream obj = new ObjectOutputStream(file);
        obj.writeObject(list);
        obj.close();
        file.close();
    }
    public void deleteRecord()
    {
        System.out.println("Enter Student ID : ");
        int id = input.nextInt();
        int flg = -1;
        for(int i=0; i<list.size(); i++)
        {
            if(list.get(i).getId()==id)
            {
                flg = i;
            } 
        }
        if(flg==-1)
        {
            System.out.println("Record not found..");
        }
        else
        {
            
            System.out.printf("Record of %s is deleted.\n",list.get(flg).getName());
            list.remove(flg);
        }
    }
    public void updateRecord()
    {
        System.out.println("Enter Student ID : ");
        int id = input.nextInt();
        int flg = -1;
        for(int i=0; i<list.size(); i++)
        {
            if(list.get(i).getId()==id)
            {
                flg = i;
            } 
        }
        if(flg==-1)
        {
            System.out.println("Record not found..");
        }
        else
        {
            input.nextLine();
            System.out.printf("Update Record of Mr.%s.\n",list.get(flg).getName());
            System.out.println("Enter New Name : ");
            list.get(flg).setName(input.nextLine());
            System.out.println("Enter New GPA : ");
            list.get(flg).setGPA(input.nextDouble());
            System.out.println("Record Updated.....");
        }
    }
    
}
