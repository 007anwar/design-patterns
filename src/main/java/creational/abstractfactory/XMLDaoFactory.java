package creational.abstractfactory;

public class XMLDaoFactory extends DaoAbstractFactory{
    @Override
    public Dao createDao(String type) {
        if("emp".equals(type))
            return new XMLEmpDao();
        else if ("dept".equals(type))
            return new XMLDeptDao();
        return null;
    }
}
