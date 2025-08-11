package creational.singleton;

import java.io.*;

public class TestSerialize {
    public static void main(String[] args) {
        DateUtils dateUtils1 = DateUtils.getInstance();
        DateUtils dateUtils2;
        try {
            ObjectOutputStream objectOutputStream =
                    new ObjectOutputStream(new FileOutputStream(new File("/Users/anwarmulla/Documents/source/designpatterns/src/main/resources/singleton.dateutil.ser")));
            objectOutputStream.writeObject(dateUtils1);
            ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(new File("/Users/anwarmulla/Documents/source/designpatterns/src/main/resources/singleton.dateutil.ser")));
            dateUtils2 = (DateUtils) objectInputStream.readObject();
            System.out.println(dateUtils2==dateUtils1);



        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
