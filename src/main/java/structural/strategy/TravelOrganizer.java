package structural.strategy;

public class TravelOrganizer implements TravelStrategy{
   private final TravelStrategy travelStrategy;

    public TravelOrganizer(TravelStrategy travelStrategy) {
        if(travelStrategy==null)
            throw new RuntimeException("travel strategy cannot be null");
        this.travelStrategy = travelStrategy;
    }

    @Override
    public void travel(String source, String destination) {
        System.out.println("Travel organizer is routing you via appropriate root");
        travelStrategy.travel(source,destination);
    }
}
