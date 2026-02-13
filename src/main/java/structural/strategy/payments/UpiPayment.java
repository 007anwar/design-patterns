package structural.strategy.payments;

public class UpiPayment implements Payment {
    private String upiId;
     UpiPayment(String upiId)
     {
         this.upiId=upiId;
     }

    @Override
    public void pay(double amount) {
        System.out.println("Paying "+amount+" via id "+upiId);
    }
}
