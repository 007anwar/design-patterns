package creational.factory;

public class CheesePizza implements Pizza{
    @Override
    public void prepare() {
        System.out.println("preparing cheese pizza");
    }

    @Override
    public void bake() {
        System.out.println("baking cheeze pizza");
    }

    @Override
    public void cut() {
        System.out.println("cutting cheeze pizza");
    }
}
