package creational.factory;

public class TestFactory {
    public static void main(String[] args) {
        Pizza veg = PizzaFactory.orderPizza("veg");
        veg.prepare();
        veg.bake();
        veg.cut();

    }
}
