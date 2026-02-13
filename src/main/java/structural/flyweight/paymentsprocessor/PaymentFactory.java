package structural.flyweight.paymentsprocessor;

import java.util.HashMap;
import java.util.Map;

public class PaymentFactory {

    private static Map<String,CreditCardPayment> pool=new HashMap();

    public static Payment getPaymentMethod(String provider){
        if(!pool.containsKey("key"+provider))
        {
            pool.put("key"+provider,new CreditCardPayment(provider));
        }
        return pool.get("key"+provider);
    }
}
