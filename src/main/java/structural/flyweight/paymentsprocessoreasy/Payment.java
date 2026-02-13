package structural.flyweight.paymentsprocessoreasy;

import creational.abstractfactory.Dao;

public interface Payment {
    void pay(String id, Double amount);
}
