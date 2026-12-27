//Calculating area of rectangle 
import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        //Declaring and intialising variables first here for sake of good lookin!!
        //also these variables are intialsied so for first running of program at least it will work 
        //so we cna check if our program works or not
        //then we can take user input
        double Length=0;
        double Breadth=0;
        double Area=0;
        Scanner scanner=new Scanner(System.in);//yaha pe module Scanner use hota hain!!
        System.out.print("Enter the length of rectangle: ");
        Length=scanner.nextDouble();
        System.out.print("Enter the breadth of rectangle: ");
        Breadth=scanner.nextDouble();
        Area=Length*Breadth;//Writing formula just like C/C++
        System.out.print("Area of the rectangle is: "+Area+" cm2");
        scanner.close();
        
        
        
    }
    
}
//this is the first code i wrote by myself 
//i think confiednce will come as i proceed 
//but to get better i have to proceed!!!
