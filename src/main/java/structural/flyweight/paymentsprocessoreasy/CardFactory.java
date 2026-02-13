package structural.flyweight.paymentsprocessoreasy;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class CardFactory {
    private  static final Map<String,CreditCard> creditCardMap=new HashMap<>();
    public static CreditCard getCard(String provider)
    {
        return Optional.ofNullable(creditCardMap.get(provider)).orElseGet(()->{
            CreditCard creditCard = new CreditCard(provider);
            creditCardMap.put(provider,creditCard);
            return creditCard;
        });
    }
}
