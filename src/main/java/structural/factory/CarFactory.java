package structural.factory;

import java.util.HashMap;
import java.util.Map;

public class CarFactory {
    private static final Map<String,CarType> carTypes=new HashMap<>();

    public static CarType getCarType(String model,String color,String type)
    {
        String key=model+"-"+color+"-"+type;
        carTypes.putIfAbsent(key,new CarType(model,color,type));
        return carTypes.get(key);
    }

}
