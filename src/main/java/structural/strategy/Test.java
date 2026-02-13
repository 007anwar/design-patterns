package structural.strategy;

public class Test {
    public static void main(String[] args) {

        double bill = new ShopingCart(new NoDiscount()).checkOut(100);
        System.out.println("Final bill: "+bill);
    }
}
