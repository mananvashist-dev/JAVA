//So now how to take user inputs in java??
//To do this we have to use scanner 
//and for that we have to import utility like this see below:
import java.util.Scanner;//importing Scanner module
public class Main{
    public static void main(String[] args){
        Scanner scanner =new Scanner(System.in);//so to accept user input we have to create a scanner Object from Scanner module
        System.out.println("Enter ur Name: ");
        scanner.nextLine();//this will allow us to write our input
        //But for user to use this input we have to take it in as a variable
        String name=scanner.nextLine();
        //nextLine here reads strings with space 
        //but if we don't need any string then we can just use
        //next() it will ignore any stuff after space in string
        //its code is like scanner.next()
        //Also for inputing integer we will use nextInt
        System.out.print("Enter ur age ");
        int age=scanner.nextInt();
        //Similarly for double or float there is a method 
        System.out.println("what is ur gpa? ");
        double gpa=scanner.nextDouble();
        //How to accpet boolean?
        System.out.println("are u a student(True/False)");
        boolean isStudent=scanner.nextBoolean();
        
        System.out.println("this code is written by "+name);
        System.out.println("Ur age is "+age+" years old!!");
        System.out.println("Ur gpa is "+gpa);
        System.out.println("So are u a student?"+isStudent);
        scanner.close();//very important
    }
}
