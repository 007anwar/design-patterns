package structural.strategy;

public class LandTravel implements TravelStrategy{
    @Override
    public void travel(String source, String destination) {
        System.out.println("Traveling by Land from "+source+" to "+destination);
    }
}
