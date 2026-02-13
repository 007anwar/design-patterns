package structural.decorator.coffee;

public class Late implements Coffee{
    @Override
    public void brew() {
        System.out.println("Brewing Lateee.....");
    }
}
