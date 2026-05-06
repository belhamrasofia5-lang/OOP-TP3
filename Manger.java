package exo3;

public class Manger extends Employee {
    private double bonus;

    
    public Manger(String name, double salary, double bonus) {
        super(name, salary); // call parent constructor
        this.bonus = bonus;
    }

    public double getTotalSalary() {
        return getSalary() + bonus;
    }

   
    public String toString() {
        return super.toString() + 
               " | Bonus: " + bonus + 
               " | Total Salary: " + getTotalSalary();
    }
}