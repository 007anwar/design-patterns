package structural.decorator.coffee;

public class Tes {
    public static void main(String[] args) {
       new CreameDecorator (new SugarDecorator(new Late())).brew();
    }
}
