 
package hotelmanagment;
 
public class StandardRoom extends Room{
    private  double breakfastPerDay;
    private double wifiFlatFee;
    public StandardRoom(int rn, String name, double rate, double breakfast, double wifi)
    {
        super(rn, name, rate);
        this.breakfastPerDay = breakfast;
        this.wifiFlatFee = wifi;
    }
    @Override
    public double calculateTotalStayBill()
    {
        return (this.breakfastPerDay*3)+this.wifiFlatFee+super.calculateTotalStayBill();
    }
}
