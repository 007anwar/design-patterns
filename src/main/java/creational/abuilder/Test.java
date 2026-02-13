package creational.abuilder;

public class Test {
    public static void main(String[] args) {
        Laptop apple = new Laptop.LaptopBuilder().
                brand("Apple").
                ram("8GB").
                build();
        System.out.println(apple);


    }
}
