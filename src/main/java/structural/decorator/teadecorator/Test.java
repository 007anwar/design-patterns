package structural.decorator.teadecorator;

public class Test {
    public static void main(String[] args) {
        new SugarDecorator(new AssamTea()).make();
    }
}
