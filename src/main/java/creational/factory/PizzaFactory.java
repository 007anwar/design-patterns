package creational.factory;

public class PizzaFactory {
    public static Pizza orderPizza(String type){
        Pizza p=null;
        if("cheese".equals(type))
            p=new CheesePizza();
        else if("chicken".equals(type))
            p=new CheesePizza();
        else if("veg".equals(type))
            p=new VegPizza();
        return p;
    }
}
