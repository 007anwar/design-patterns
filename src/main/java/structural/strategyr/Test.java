package structural.strategyr;

public class Test {
    public static void main(String[] args) {
        new PaymentsProvider
                (new CardService(123456789))
                .pay(10);

        new PaymentsProvider(new UpiService("test.icici.com")).pay(30);
    }
}
