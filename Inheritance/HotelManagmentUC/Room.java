 
package hotelmanagment;
 
public class Room 
{
    protected int roomNumber;
    protected String guestName;
    protected double baseNightRate;
    protected int[] dailyServiceCharges = new int[3];
    protected static int totalRoom;
    
    public Room(int no,String name, double rate)
    {
        this.roomNumber = no;
        this.guestName = name;
        this.baseNightRate = rate;
        totalRoom++;
    }
    
    public void setDailyCharges(int[] charges)
    {
        if(charges.length!=3)
        {
               System.out.println("Please enter exactly 3 days of charges.");
        }
        else
        {
            this.dailyServiceCharges=charges;
        }
    }
    public int calculateServiceTotal()
    {
        int total=0;
        for(int i=0;i<this.dailyServiceCharges.length;i++)
        {
            total+=this.dailyServiceCharges[i];
        }
        return total;
    }
    public double calculateTotalStayBill()
    {
        return (this.baseNightRate*3)+this.calculateServiceTotal();
    }
    @Override
    public String toString()
    {
        return String.format("Room NO. : %d\nGuest Name : %s\nDaily Charges %.2f\n",this.roomNumber,this.guestName,this.baseNightRate);
    }
    
}
