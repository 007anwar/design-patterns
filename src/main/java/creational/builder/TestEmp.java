package creational.builder;

public class TestEmp {
    public static void main(String[] args) {
        new Employee.EmployeeBuilder().setName("").build();

    }
}
