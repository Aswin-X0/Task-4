import java.util.Scanner;

public class Weekdays {
    public static void main(String[] args) {
        String[] days = {" " , "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the day : ");
        int i = sc.nextInt();

        try{
            System.out.println("day : " + days[i]);
        }
        catch(ArrayIndexOutOfBoundsException error){
            System.out.println("please enter value between 1 to 7");
        }
    }

}
