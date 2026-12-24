class Rider 
{
    private String riderId;
    private String name;

    public Rider(String riderId, String name)
    {
        this.riderId = riderId;
        setname(name);
    }

    public String getRiderId()
    {
        return riderId;
    }
    
    void setRIderId(String riderId)
    {
        this.riderId = riderId;
    }

    public String getName()
    {
        return name;
    }

    void setname(String name)
    {
        this.name = name;
    }
}
