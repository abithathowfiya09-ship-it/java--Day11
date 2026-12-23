class Employee {

    private String name;
    private String id;
    private double salary;

    Employee(String name, String id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    double getSalary() {
        return salary;
    }

    void display() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
        System.out.println("Basic Salary: " + salary);
    }
}

class Developer extends Employee {

    private double allowance;

    Developer(String name, String id, double salary, double allowance) {
        super(name, id, salary);
        this.allowance = allowance;
    }

    double calculateSalary() {
        return getSalary() + allowance;
    }

    void display() {
        super.display();
        System.out.println("Role: Developer");
        System.out.println("Technical Allowance: " + allowance);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

class JavaDeveloper extends Developer {

    private double bonus;

    JavaDeveloper(String name, String id, double salary,
                  double allowance, double bonus) {

        super(name, id, salary, allowance);
        this.bonus = bonus;
    }

    void display() {
        System.out.println("Role: Java Developer");
        System.out.println("Basic Salary: " + getSalary());
        System.out.println("Java Bonus: " + bonus);
        System.out.println("Total Salary: " +
                (calculateSalary() + bonus));
    }
}

class PythonDeveloper extends Developer {

    private double bonus;

    PythonDeveloper(String name, String id, double salary,
                    double allowance, double bonus) {

        super(name, id, salary, allowance);
        this.bonus = bonus;
    }

    void display() {
        System.out.println("Role: Python Developer");
        System.out.println("Basic Salary: " + getSalary());
        System.out.println("Python Bonus: " + bonus);
        System.out.println("Total Salary: " +
                (calculateSalary() + bonus));
    }
}

class Manager extends Employee {

    private double allowance;

    Manager(String name, String id, double salary, double allowance) {
        super(name, id, salary);
        this.allowance = allowance;
    }

    void display() {
        super.display();
        System.out.println("Role: Manager");
        System.out.println("Management Allowance: " + allowance);
        System.out.println("Total Salary: " +
                (getSalary() + allowance));
    }
}

public class SalarySystem {

    public static void main(String[] args) {

        JavaDeveloper j = new JavaDeveloper(
            "Saran", "EMP101", 30000, 5000, 3000
        );

        PythonDeveloper p = new PythonDeveloper(
            "Arun", "EMP102", 35000, 4000, 2000
        );

        Manager m = new Manager(
            "Kumar", "EMP103", 40000, 10000
        );

        Developer d = new Developer(
            "Ravi", "EMP104", 25000, 5000
        );

        j.display();

        System.out.println();

        p.display();

        System.out.println();

        m.display();

        System.out.println();

        d.display();
    }
}