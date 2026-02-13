package structural.strategy;

import java.util.Map;

public class TestTravel {
    enum TravelModes{LAND,AIR,WATER}
    public static void main(String[] args) {
        Map<TravelModes,TravelStrategy> travelModes=getTravelModes();
        new TravelOrganizer(travelModes.get(TravelModes.AIR)).travel("Mumbai","Dubai");
    }
     static Map<TravelModes, TravelStrategy> getTravelModes() {
        return Map.of(TravelModes.LAND,new LandTravel(),TravelModes.AIR,new AirTravel(),TravelModes.WATER,new WaterTravel());
    }
}
