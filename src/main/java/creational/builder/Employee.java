package creational.builder;

public class Employee {
    private String name;
    private Integer id;
    public Employee(EmployeeBuilder employeeBuilder) {
        this.name=employeeBuilder.name;
        this.id=employeeBuilder.id;
    }

    public static class EmployeeBuilder{
        private String name;
        private Integer id;

        public EmployeeBuilder setName(String name)
        {
            this.name=name;
            return this;
        }
        public EmployeeBuilder setId(Integer id)
        {
            this.id=id;
            return this;
        }
        public Employee build()
        {
            return new Employee(this);
        }
    }
}
