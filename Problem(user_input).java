//one common issue when accepting a integer or double then accepting a string 
import java.util.Scanner;//rember semi colon comes here 
public class Main{
    public static void main(String[] args){
        Scanner scanner= new Scanner(System.in);//rember this line 
        System.out.print("Enter your age mann: ");
        int age=scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter ur name now: ");
        String name=scanner.next();
        System.out.println("Your age is:"+age);
        System.out.println("So ur nick name is:"+name);
        scanner.close();
        
        
    }
}
//we write scanner.nextline after taking accepting input(int/double) other wise in buffer there will be '\n'
//which is automatically accpeted by the string input 
//so to solve this probelm and flush out the buffer we use scanner.nextLine(); !!
