package lr2;

public class EmployeeTest {
    public static void main(String[] args) {

        Employee e1 = new Employee("Vasya", "Pupkin", 10000);
        Employee e2 = new Employee("Vasilisa", "Pupkina", 15000);

        System.out.println("Годовая зарплата 1: " + (e1.getMonthlySalary() * 12));
        System.out.println("Годовая зарплата 2: " + (e2.getMonthlySalary() * 12));

        e1.setMonthlySalary(e1.getMonthlySalary() * 1.10);
        e2.setMonthlySalary(e2.getMonthlySalary() * 1.10);

        System.out.println("После увеличения:");
        System.out.println("Годовая зарплата 1: " + (e1.getMonthlySalary() * 12));
        System.out.println("Годовая зарплата 2: " + (e2.getMonthlySalary() * 12));
    }
}

