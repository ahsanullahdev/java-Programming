 
package hotelmanagment;
 
import java.util.Scanner;

public class HotelManagment {
 
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);
          
         
//        while(true)
//        {
//            System.out.println("Welcome to Triple One");
//            System.out.println("1) New Basic Entery.");
//            System.out.println("2) New Standard Entery");
//            System.out.println("3) View Room Detial by Room No.");
//            System.out.println("4) Total Booked Room");
//            System.out.println("5) Exit");
//            int op = input.nextInt();
//            if(op==1)
//            {
                
                System.out.println("Enter Name : ");
                String name = input.nextLine();
                System.out.println("Enter Room No.");
                int room = input.nextInt();
                System.out.println("Enter Night Charges");
                double charge = input.nextDouble();
                Room r = new Room(room, name, charge);
                int[] charges = new int[3];
                for(int i=0;i<3;i++)
                {

                    System.out.printf("Enter Day %d Services Charges.",i+1);
                    charges[i]=input.nextInt();
                }
               r.setDailyCharges(charges);
               System.out.printf("%s\n",r);
               System.out.printf("Total Services Charges : %d\n",r.calculateServiceTotal());
               System.out.printf("Total Stay Charges : %.2f\n",r.calculateTotalStayBill());
               StandardRoom r2 = new StandardRoom(room, name, charge, 1400, 1200);
               int[] charges1 = new int[3];
                for(int i=0;i<3;i++)
                {

                    System.out.printf("Enter Day %d Services Charges.",i+1);
                    charges1[i]=input.nextInt();
                }
               r2.setDailyCharges(charges1);
               System.out.printf("%s\n",r2);
               System.out.printf("Total Services Charges : %d\n",r2.calculateServiceTotal());
               System.out.printf("Total Stay Charges : %.2f\n",r2.calculateTotalStayBill());
               
               
               System.out.printf("Total Rooms %d\n",Room.totalRoom);
//            }
//            else
//                if(op==5)
//                {
//                    System.out.println("Thanks");
//                    break;
//                }
            
   //     }
    }
    
}
