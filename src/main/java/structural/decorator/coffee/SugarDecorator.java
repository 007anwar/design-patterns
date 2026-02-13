package structural.decorator.coffee;

public class SugarDecorator implements Coffee{
    Coffee coffee;
    public SugarDecorator(Coffee coffee) {
     this.coffee=coffee;
    }

    @Override
    public void brew() {
        coffee.brew();
        System.out.println("adding sugar to coffee");

    }
}
