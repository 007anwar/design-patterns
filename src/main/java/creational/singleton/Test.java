package creational.singleton;

import java.util.HashSet;
import java.util.Set;

public class Test {
    public static void main(String[] args) {
        Set<DateUtils> dateUtilsSet=new HashSet<>();

       Runnable r=()->{
           DateUtils dateUtils = DateUtils.getInstance();
           dateUtilsSet.add(dateUtils);
       };
        for (int i = 0; i <200 ; i++) {
            Thread t=new Thread(r);
            t.start();
        }
        dateUtilsSet.forEach(dateUtils -> System.out.println(dateUtils));
    }
}
