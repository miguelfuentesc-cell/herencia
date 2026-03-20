package employees;

public class Employee {
    public String nombre;
    public String cargo;
    public double salary;
    public double percentBonus;
    public double totalSalary = 0.0;


    public Employee (String nombre, String cargo, double salary){

        this.nombre = nombre;
        this.cargo = cargo;
        this.salary = salary;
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


    public void trabajar() {
        System.out.println(nombre + " está trabajando.");
    }

    public void mostrarInfo(){
        System.out.println("ID: "+ cargo);
        System.out.println("Nombre: "+ nombre);
        System.out.println("Salario: " + salary);
    }

}
