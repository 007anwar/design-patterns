package structural.flyweight.paymentsprocessoreasy;

//shared object
public class CreditCard {

    String provider;
    public CreditCard(String provider) {
        this.provider = provider;
    }

    public String getProvider() {
        return provider;
    }
}
