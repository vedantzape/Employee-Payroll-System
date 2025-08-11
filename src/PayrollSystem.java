import java.util.ArrayList;

public class PayrollSystem {

    private ArrayList<Employee> employeeList;

    public PayrollSystem(ArrayList<Employee> employeeList) {
        this.employeeList = employeeList;
    }

    public void addEmployee(Employee employee){
        employeeList.add(employee);
    }

    public void removeEmployee(int id){
        Employee employeeToRemove = null;
        for (Employee employee : employeeList){
            if (employee.getId() == id){
                employeeToRemove = employee;
            }
        }
        if (employeeToRemove != null){
            employeeList.remove(employeeToRemove);
        }
    }
    public void displayEmployee(){
        for (Employee employee : employeeList){
            System.out.println(employee);
        }
    }
}

class Main{
    public static void main(String[] args) {
        PayrollSystem payrollSystem = new PayrollSystem(new ArrayList<>());
        FullTimeEmployee emp1 = new FullTimeEmployee(1,"Vedant",100000);
        PartTimeEmployee emp2 = new PartTimeEmployee(2,"Vipul",1000,20);

        System.out.println();
        System.out.println();
        payrollSystem.addEmployee(emp1);
        payrollSystem.addEmployee(emp2);
        System.out.println("Initial Employees Details");
        payrollSystem.displayEmployee();
        System.out.println();
        System.out.println();
        System.out.println("Removing Employees");
        payrollSystem.removeEmployee(2);
        System.out.println();
        System.out.println("Remaining Employees Details");
        payrollSystem.displayEmployee();
    }
}
