

public abstract class Employee {

    private String name;

    private int id;

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public abstract double calculateSalary();

    @Override
    public String toString() {
        return "Employee [name=" + name + ", id=" + id + ", salary=" + calculateSalary() + "]";
    }
}