/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exception;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author Ahsan Ullah
 */
public class Division {
    private int age;
    public void setAge(int age)
    {
        if(age>0)
        {
            this.age = age;
        }
        else 
        {
            throw new IlegalAgeException("Age can't be negative");
        }
    }
    public static int divide(int num, int denum)
    {
        return num/denum;
    }
    public static void recordStore() throws IOException
    {
        FileWriter fr = new FileWriter("rec1.txt",true);
        
    }
    
}
