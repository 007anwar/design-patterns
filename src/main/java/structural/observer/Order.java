package structural.observer;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

//A concrete subject 
public class Order {

    private String id;

    private double shippingCost;
    //cost of items
    private double itemCost;

    private double discount;
    //no of items
    private int count;

    public Order(String id) {
        this.id = id;
    }

    public double getTotal() {
        return itemCost - discount + shippingCost;
    }

    private List<OrderObserver> orderObservers=new ArrayList();
    public void addItem(double price) {
        itemCost += price;
        count ++;
        orderObservers.forEach(orderObserver -> orderObserver.updated(this));
    }

    public int getCount() {
        return count;
    }

    public void setShippingCost(double cost) {
        this.shippingCost = cost;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getItemCost() {
        return itemCost;
    }

    @Override
    public String toString() {

        return "Order#"+id+"\nItem cost:"+itemCost+"\nNo. of items:"+count
                +"\nShipping cost:"+shippingCost+"\nDiscount:"+discount
                +"\nTotal:"+getTotal();
    }

    public void attach(OrderObserver orderObserver)
    {
        this.orderObservers.add(orderObserver);
    }
    public void detach(OrderObserver orderObserver)
    {
        this.orderObservers.remove(orderObserver);
    }


}
