public class Car
{
    // protected "hides" data so it can only be changed within the class
    protected double miles;
    protected String color;
    // this constructor allows the attributes to be set when
    // instantiating a new Car object
    public Car ( double newMiles, String newColor )
    {
        miles = newMiles;
        color = newColor;
    }
    // this default constructor assigns the attributes to be set when
    // instantiating a new Car object without providing any parameters
    // note that here the default will be a blue car with 0 miles
    public Car ( )
    {
        color = "blue";
        miles = 0;
    }

    public double getMiles ( )
    {
        return miles;
    }

    public String getColor ( )
    {
        return color;
    }

    public void changeMiles ( double inputMiles )
    {
        miles = inputMiles;
    }

    public void changeColor ( String inputColor )
    {
        color = inputColor;
    }


    public String toString ( )
    {
        return "the miles are: " + miles + " and the color: " + color;
    }
}