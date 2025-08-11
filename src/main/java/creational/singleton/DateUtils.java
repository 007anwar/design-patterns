package creational.singleton;

import java.io.Serializable;

public class DateUtils implements Serializable {
    private static DateUtils instance;
    public static DateUtils getInstance()
    {
        synchronized (DateUtils.class) {
            if (instance == null)
                instance = new DateUtils();
            return instance;
        }
    }

//    public Object readResolve()
//    {
//        return instance;
//    }

}

