package structural.factory;

public class CarType {
    private final String model;
    private final String color;
    private final String type;

    public CarType(String model, String color, String type) {
        this.model = model;
        this.color = color;
        this.type = type;
    }

    public void displayCar(int driverId,String location)
    {
        System.out.println("Car model "+model+" color "+color+" type "+type+"" +
                "driver id "+driverId+ " location "+location);
    }
}
