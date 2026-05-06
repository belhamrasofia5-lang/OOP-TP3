package EXO2;

public class Student extends Person {
	private double grade;

   
    public Student(String name, int age, double grade) {
        super(name, age); // call parent constructor
        this.grade = grade;
    }

  
    public boolean isPassed() {
        return grade >= 10;
    }
}
