class AgeNotWithinRangeException extends Exception {
    public AgeNotWithinRangeException(String message) {
        super(message);
    }
}

class NameNotValidException extends Exception {
    public NameNotValidException(String message) {
        super(message);
    }
}

class Student {
    int rollNo;
    String name;
    int age;
    String course;

    public Student(int rollNo, String name, int age, String course)
    throws AgeNotWithinRangeException, NameNotValidException {
        this.rollNo = rollNo;
        this.course = course;

        if (age < 15 || age > 21) 
        {
            throw new AgeNotWithinRangeException("Age is not between 15 and 21");
        }

        if (!name.matches("[a-zA-Z ]+")) 
        {
            throw new NameNotValidException("Name contains numbers or special symbols");
        }

        this.name = name;
        this.age = age;
    }

    public void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name   : " + name);
        System.out.println("Age    : " + age);
        System.out.println("Course : " + course);
    }
}

public class Students {
    public static void main(String[] args) {
        try {
            Student s1 = new Student(101 , "Ash" , 20 , "JAVA");
            s1.display();
            Student s2 = new Student(101 , "A+h" , 20 , "JAVA");
            s2.display();
        } catch (AgeNotWithinRangeException | NameNotValidException error) {
            System.out.println("Exception: " + error.getMessage());
        }
    }
}