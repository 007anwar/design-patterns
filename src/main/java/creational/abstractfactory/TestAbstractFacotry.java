package creational.abstractfactory;

public class TestAbstractFacotry {
    public static void main(String[] args) {
        DaoAbstractFactory xml = DaoFactoryProducer.produce("xml");
        Dao emp = xml.createDao("dept");
        emp.save();
    }
}
