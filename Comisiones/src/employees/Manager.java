package employees;

public class Manager extends Employee {

    public String nombre;
    public String cargo;
    public double salary;
    public double percentBonus;
    public double totalSalary = 0.0;

    public Manager(String nombre, String cargo, double salary) {

        super(nombre, cargo, salary);
    }

    public double calculateSalary(double percentBonus){
        double valorBono = salary * percentBonus;//5000
        this.totalSalary =  salary + valorBono;//100.000 + 5000

        System.out.println("salario total: " + this.totalSalary);
        return  totalSalary;
    }

    public void calculateSalary(){
        System.out.println("salario sin bono: " + this.salary );
    }
    public void mostrarInfo(){
        System.out.println("ID: "+ cargo);
        System.out.println("Nombre: "+ nombre);
        System.out.println("Salario: " + salary);
    }
}
