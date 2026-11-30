class Employee {

    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    double calculateSalary() {
        return salary;
    }
}

class Manager extends Employee {

    double bonus;

    Manager(String name, double salary, double bonus) {
        super(name, salary);
        this.bonus = bonus;
    }

    @Override
    double calculateSalary() {
        return super.calculateSalary() + bonus;
    }
}

public class Task29 {
    public static void main(String[] args) {

        Employee[] employees = {
                new Employee("Ali", 50000),
                new Manager("Sara", 70000, 15000),
                new Employee("Ahmed", 45000),
                new Manager("Ayesha", 80000, 20000)
        };

        for (int i = 0; i < employees.length; i++) {

            System.out.println(
                    employees[i].name + " Salary: "
                            + employees[i].calculateSalary()
            );
        }
    }
}