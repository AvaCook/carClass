public class Hybrid extends Car{
    protected double percentCharged;

    public Hybrid ( double newMiles, String newColor, double newPercentCharged )
    {
        super(newMiles, newColor);
        percentCharged = newPercentCharged;
    }
    public Hybrid ( )
    {
        super();
        percentCharged = 0;
    }
    public double getPercentCharged ( )
    {
        return percentCharged;
    }
    public void changePercentCharged ( double inputPercentCharged )
    {
        percentCharged = inputPercentCharged;
    }
    public String toString ( )
    {
        return super.toString() + " and the percent charged: " + percentCharged;
    }
}
