package structural.decorator;

public class CheezePizzaDecorator extends PizzaDecorator{
    public CheezePizzaDecorator(Pizza pizza) {
        super(pizza);
    }

    @Override
    public void bake() {
        super.bake();
        System.out.println("adding cheeze toppings");
    }
}
