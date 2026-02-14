package structural.composite;

import java.util.ArrayList;
import java.util.List;

public class PaymentGroup implements Payment {
    List<Payment> payments=new ArrayList<>();

    public void addPayment(Payment payment)
    {
        payments.add(payment);
    }
    @Override
    public void pay() {
        payments.forEach(payment -> payment.pay());
    }
}
