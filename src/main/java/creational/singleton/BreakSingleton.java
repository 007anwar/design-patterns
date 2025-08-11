package creational.singleton;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class BreakSingleton {
    public static void main(String[] args) {
        DateUtils instance1 = DateUtils.getInstance();
        DateUtils instance2=null;

        try {
            Constructor[] declaredConstructor = DateUtils.class.getDeclaredConstructors();
            for (Constructor constructor : declaredConstructor) {
                constructor.setAccessible(true);
                instance2 = (DateUtils) constructor.newInstance();
            }
        } catch (InstantiationException | IllegalAccessException |
                 InvocationTargetException e) {
            throw new RuntimeException(e);
        }
        System.out.println(instance1.hashCode());
        System.out.println(instance2.hashCode());
    }
}
