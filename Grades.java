import java.util.HashMap;

class Grade {
        HashMap<String, Integer> studentGrades = new HashMap<>();

public void addstudent(String name, int grade){
    studentGrades.put(name , grade);
    System.out.println("name added " +name);

}

public void remove(String name){
        if (studentGrades.containsKey(name)) {
            studentGrades.remove(name);
            System.out.println(" removed name " + name);
        } else {
            System.out.println("Student not found.");
        }
}

public void displaystudent(String name){
    if (studentGrades.containsKey(name)) {
        System.out.println(" Student Grade = " + studentGrades.get(name));
    }else{
        System.out.println("student not found");
    }

}
}

public class Grades {
    public static void main(String[] args) {
        Grade g1 = new Grade();

        g1.addstudent("Ash", 70);
        g1.addstudent("Arjun", 71);
        g1.addstudent("sara", 73);
        g1.addstudent("kratos", 90);


        g1.displaystudent("Arjun");


        g1.remove("kratos");
        
    }
    
}
