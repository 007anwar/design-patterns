package structural.factory;

public class RideShareApp {
    public static void main(String[] args) {
        CarType whiteSedan = CarFactory.getCarType("Toyota", "White", "Sedan");
        CarType blackSedan = CarFactory.getCarType("Toyota", "Black", "Sedan");
        whiteSedan.displayCar(101,"Dhanori");
        blackSedan.displayCar(102,"Viman nagar");


        CarType whiteSedaAnother = CarFactory.getCarType("Toyota", "White", "Sedan");
        System.out.println("Are same cars? "+(whiteSedan==whiteSedaAnother));
    }
}
