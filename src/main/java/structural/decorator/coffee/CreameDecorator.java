package structural.decorator.coffee;

public class CreameDecorator implements Coffee {
    Coffee coffee;
    public CreameDecorator(Coffee coffee) {
      this.coffee=coffee;
    }

    @Override
    public void brew() {
        coffee.brew();
        System.out.println("doing cream work");

    }
}
