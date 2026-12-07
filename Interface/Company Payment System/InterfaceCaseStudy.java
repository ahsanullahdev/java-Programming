 
package interfacecasestudy;
import java.util.Random;
 
public class InterfaceCaseStudy {
 
    public static void main(String[] args) 
    {
         Payable[] rec = new Payable[4];
//         rec[0] = new Salaried("Ahsan Ullah", "SP26-BCS-036", 35000);
//         rec[1] = new Salaried("Fahad Khan", "SP26-BCS-031", 37000);
//         rec[2] = new Invoice(500000, 12345);
//         rec[3] = new Invoice(800000, 12325);
         double sum= 0.0;
         int op;
         Random rd = new Random();
         
          for(int i=0;i<rec.length;i++)
          {
              op = rd.nextInt(2)+1;
               
               if(op==1)
               {
                   rec[i] = new Salaried();
                   rec[i].inputData();
                   sum+=rec[i].getPayment();
               }
               else if(op==2)
               {
                   rec[i] = new Invoice();
                   rec[i].inputData();
                   sum+=rec[i].getPayment();
               }
          }
          for(int i=0;i<rec.length;i++)
          {
              System.out.printf("%s",rec[i]);
              System.out.println("------------------------------");
          }
          System.out.printf("Total Bill : %.2f\n",sum);
          
          
    }
    
}
