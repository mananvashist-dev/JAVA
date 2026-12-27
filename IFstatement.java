//If Statement less goo baby
//performs something if condition is true!!
import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        boolean isStudent;
        String name;
        System.out.print("Are u a student(True/False): ");
        isStudent=scanner.nextBoolean();
        System.out.print(" and What is ur name huh? : ");
        name=scanner.next();
        
        if(name.isEmpty()){
            System.out.println("Answer me mann!!");
        }
        else{
            System.out.println("Nah I will call u "+name+" Instead");
        }
        
    
        if(isStudent){
            System.out.println("Sad life mann!!");
        }
        else{
            System.out.println("U are free!!");
        }
        scanner.close();
    }
}
//We can use else if() in between if and else ( if like something which doesn't satsify both if and else!!!)
