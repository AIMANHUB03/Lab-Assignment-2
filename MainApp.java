public class MainApp 
{
    public static void main(String[] args) 
    {
        DeliveryBike[] bikes = new DeliveryBike[2];
        bikes[0] = new DeliveryBike("JA1234", 50.0);
        bikes[1] = new DeliveryBike("JB1234", 35.0);
        Rider rider1 = new Rider("R101", "Ahmad");
        Rider rider2 = new Rider("R102", "Siti");

        bikes[0].assignRider(rider1);
        bikes[1].assignRider(rider2);

        for(int i=0;i<=2;i++)
        {
            bikes[i].displayDetails();
        }
    }

}
