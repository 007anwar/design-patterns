package creational.abstractfactory;

public class DbDaoFactory extends DaoAbstractFactory{
    @Override
    public Dao createDao(String type) {
        if("emp".equals(type))
            return new DbEmpDao();
        else if ("dept".equals(type))
            return new DbDeptDao();
        return null;
    }
}
