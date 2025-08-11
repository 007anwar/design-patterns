package creational.factoryassignment;

public class PersonFactory {
    public static Person getPerson(String gender) {
        return gender.equals("Male") ? new Male() : new Female();
    }
}
