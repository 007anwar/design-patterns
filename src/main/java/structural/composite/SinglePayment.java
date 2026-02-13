package structural.composite;

public class SinglePayment implements Payment{
    int ammount;

    public SinglePayment(int ammount) {
        this.ammount = ammount;
    }

    @Override
    public void pay() {
        System.out.println("processing pyment for amount "+ammount);

    }
}
