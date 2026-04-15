public class TDCar // this will be saved in a file called TDCar.java
{
    public static void main (String[] args)
    {
        Car Highlander = new Car(22000, "red");
        System.out.println( Highlander.getMiles() + " " + Highlander.getColor() );

        Car Highlander2 = new Car(22000, "red");
        System.out.println( Highlander2.getMiles() + " " + Highlander2.getColor() );

        Car Cars = new Car();
        System.out.println(Cars);

        Highlander2.changeColor("Silver");
        Highlander2.changeMiles(38000);
        System.out.println( Highlander2.getMiles() + " " + Highlander2.getColor() );

        int n = 4;
        Car[] fleet = new Car[n];

        for (int i=0; i<n; i++)
        {
            fleet[i] = new Car(10,"white");
        }

        for (int i=0; i<n; i++)
        {
            System.out.println(fleet[i]);
        }
    }
}
