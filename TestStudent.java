package EXO2;

public class TestStudent {
    public static void main(String[] args) {

     
        Student s = new Student("Sofia", 20, 12.5);

      
        System.out.println(s.toString());

       
        if (s.isPassed()) {
            System.out.println("Student Passed");
        } else {
            System.out.println("Student Failed");
        }
    }
}