package structural.strategy;

public class AirTravel implements TravelStrategy{
    @Override
    public void travel(String source, String destination) {
        System.out.println("Traveling by Air from "+source+" to "+destination);
    }
}
