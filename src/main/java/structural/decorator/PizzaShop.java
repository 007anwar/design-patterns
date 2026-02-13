package structural.decorator;

public class PizzaShop {
    public static void main(String[] args) {
        Pizza plainPizza = new VeggiePizzaDecorator(new CheezePizzaDecorator(new PlainPizza()));
        plainPizza.bake();

    }
}
