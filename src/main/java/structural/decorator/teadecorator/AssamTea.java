package structural.decorator.teadecorator;

public class AssamTea implements Tea{

    @Override
    public void make() {
        System.out.println("Making assam tea");
    }
}
