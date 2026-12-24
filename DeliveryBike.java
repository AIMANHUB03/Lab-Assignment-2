public class DeliveryBike 
{
    private String plateNo;
    private double fuelLevel;
    private Rider assignedRider;
    
    public DeliveryBike(String plateNo, double fuelLevel)
    {
        this.plateNo = plateNo;
        setFuelLevel(fuelLevel);
        this.assignedRider = null;
    }

    public String getPlateNo()
    {
        return  plateNo;
    }

    public void setPlateNo(String plateNo)
    {
        this.plateNo = plateNo;
    }

    public double getfuelLevel()
    {
        return fuelLevel;
    }

    public void setFuelLevel(double fuelLevel)
    {
        for(int i=0;i<fuelLevel;i++)
        {
            if (fuelLevel >= 0.0 && fuelLevel <= 100.0) 
            {
                this.fuelLevel = fuelLevel;
            }
            else
            {
                System.out.print("Fuel Level is negative!");
            }
        }
        
    }

    public void assignRider(Rider r)
    {
        this.assignedRider = r;
    }

    public void displayDetails()
    {
        System.out.println(plateNo);
        System.out.print(fuelLevel);
        System.out.println("\n");

        if (assignedRider != null) 
        {
            System.out.println("Assigned Rider: " + assignedRider.getRiderId() + " - " + assignedRider.getName());
            System.out.println("\n");
        } 
        else 
        {
            System.out.println("Assigned Rider: No Rider Assigned");
        }
    }
}
