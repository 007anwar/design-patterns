package structural.proxy;

import java.util.List;

public class CustomerProxyImpl implements Customer{
    CustomerImpl cust=new CustomerImpl();

    @Override
    public int getId() {
        return cust.getId();
    }

    @Override
    public List<Order> getOrders() {
        return List.of(new Order(1,"iphone",3),
                new Order(2,"mac",3),new Order(3,"iwatch",1));
    }
}
