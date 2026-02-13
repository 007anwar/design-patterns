package structural.observer;

public class Client {

    public static void main(String[] args) throws InterruptedException {
        Order order1=new Order("100");
        PriceObserver priceObserver1=new PriceObserver();
        order1.attach(priceObserver1);
        order1.addItem(500);
        System.out.println(order1);
        Thread.sleep(200);
    }
}
