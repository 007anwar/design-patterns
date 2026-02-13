package structural.strategyr;

public class UpiService implements PaymentService{
    private String upiId;

    public UpiService(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Processing transaction of amount: "+amount+" via UPI "+"for card upi id: "+this.upiId);
    }
}
