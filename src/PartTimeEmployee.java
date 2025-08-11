public class PartTimeEmployee extends Employee{

    private int hoursWorks;

    private double hourlyRate;

    public PartTimeEmployee(int id, String name, double hourlyRate, int hoursWorks) {
        super(id, name);
        this.hourlyRate = hourlyRate;
        this.hoursWorks = hoursWorks;
    }



    @Override
    public double calculateSalary() {
        return hoursWorks*hourlyRate;
    }
}
