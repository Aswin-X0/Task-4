class InvalidVoterAgeException extends RuntimeException {
    public InvalidVoterAgeException(String message) {
        super(message);
    }
}

class Voter {
    int id;
    String name;
    int age;


    public Voter(int id , String name , int age ){
    this.id = id;
    this.name = name;

    if (age < 18 ) {
        throw new InvalidVoterAgeException("Invalid age for voter");
    }
    this.age = age;
}

    public void display(){
        System.out.println("Id = " + id);
        System.out.println("Name =" + name );
        System.out.println("Age =" + age);
    }
}

public class Voters{
    public static void main(String[] args) {
        try{
            Voter v1 = new Voter(1, "Ash", 22); 
            v1.display();

            Voter v2 = new Voter(2, "Ash", 12);
            v2.display();
        }
        catch(InvalidVoterAgeException error)   {
            System.out.println("Exception :" + error.getMessage());
        }
    }
}