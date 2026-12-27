//more practise for user input
//THE SHOPPING CART PROGRAM!!
import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        String item;
        double price;
        int quantity;
        char currency='$';
        double total;
        
        System.out.print("What item would u like to buy? :");
        item=scanner.nextLine();
        System.out.print("What is the price of the item u are purchasing? :");
        price=scanner.nextDouble();
        System.out.print("How much u are buying? :");
        quantity=scanner.nextInt();
        
        total=price*quantity;
        
        System.out.println("So the total will be"+currency + total);
        System.out.println("Cash or Card Sir?");
        scanner.close();
    }
        
}
