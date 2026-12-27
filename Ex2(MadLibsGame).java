//now practising user input
//we will make the MAD LIBS Ill yay!!
import java.util.Scanner;
public class Main{
    public static void main(String[] args){
    Scanner scanner=new Scanner(System.in);
    String adjective1;//describe something
    String noun1;//person/place/or a thing
    String adjective2;
    String verb1;//action
    String adjective3;
    
    //taking inthe values
    System.out.print("Enter the first adjective: ");
    adjective1=scanner.nextLine();
    System.out.print("Enter the first noun: ");
    noun1=scanner.nextLine();
    System.out.print("Enter the second adjective: ");
    adjective2=scanner.nextLine();
    System.out.print("Enter the first verb: ");
    verb1=scanner.nextLine();
    System.out.print("Enter the third adjective: ");
    adjective3=scanner.nextLine();
    
    
    
    //now for the story
    System.out.println("Today i went to a "+ adjective1+" zoo.");
    System.out.println("In an exhibhit i saw a "+noun1+".");
    System.out.println(noun1+" was "+ adjective2 + " and "+ verb1+"!" );
    System.out.println("I was "+adjective3+ "!");
    
    scanner.close();
    }
}

