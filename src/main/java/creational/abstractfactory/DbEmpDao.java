package creational.abstractfactory;

public class DbEmpDao implements Dao {
    @Override
    public void save() {
        System.out.println("saving Emp to DB");
    }
}
