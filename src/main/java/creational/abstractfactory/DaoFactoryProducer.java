package creational.abstractfactory;

public class DaoFactoryProducer {
    public static DaoAbstractFactory produce(String factoryType)
    {
        if("xml".equals(factoryType))
            return new XMLDaoFactory();
        else if ("db".equals(factoryType))
            return new DbDaoFactory();
        return null;
    }
}
