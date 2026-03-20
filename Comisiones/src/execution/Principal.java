package execution;

import employees.Employee;
import employees.Manager;

public class Principal {

    public static void main(String[] args) {
        Employee emp = new Employee("josue", "empleado", 100000);
        emp.mostrarInfo();
        emp.calculateSalary(0.05);
        emp.trabajar();

        Manager man01 = new Manager("miguel", "manager", 2000000);
        man01.mostrarInfo();
        man01.calculateSalary(0.10);

    }
}
