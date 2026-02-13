package structural.strategy;

public class WaterTravel implements TravelStrategy{
    @Override
    public void travel(String source, String destination) {
        System.out.println("Traveling by Water from "+source+" to "+destination);
    }
}
