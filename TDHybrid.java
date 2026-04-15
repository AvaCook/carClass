public class TDHybrid {
    public static void main (String[] args)
    {
        Hybrid Prius = new Hybrid(22000, "red", 50);
        System.out.println( Prius.getMiles() + " " + Prius.getColor() + " " + Prius.getPercentCharged() );

        Hybrid Prius2 = new Hybrid(22000, "red", 50);
        System.out.println( Prius2.getMiles() + " " + Prius2.getColor() + " " + Prius2.getPercentCharged() );

        Hybrid Hybrids = new Hybrid();
        System.out.println(Hybrids);

        Prius2.changeColor("Silver");
        Prius2.changeMiles(38000);
        Prius2.changePercentCharged(80);
        System.out.println( Prius2.getMiles() + " " + Prius2.getColor() + " " + Prius2.getPercentCharged() );
        
    }
}
