/*
Variables are of two types:-
Primitve:-simple value stored directly in memory(stack)
ex:int,double,char,boolean
Reference:-memory address(stack) that points to heap 
ex:string,array,object
*/
/*two ways to create a varaible:
1.declaration
2.assignment
*/
public class Main{
    public static void main(String[] args){
        int age=30;//declaration and intialised too 
        int year=2025;
        int quantity=1;
        System.out.println(age);
        System.out.println("The year is "+year);
        System.out.println("The year is "+"year");
        
        double price=19.99;
        double gpa=3.5;
        double temprature =-12.5;
        System.out.println("$"+price);
        
        //char should use single quotes only 
        char grade='A';
        char symbol='$';
        char currency='$';
        
        System.out.println(symbol);
        
        boolean isStudent=true;
        boolean forSale=false;
        boolean isOnline =true;
        
        System.out.println(isStudent);
        if(isStudent == true){
            System.out.println("You are a student!!");
        }
        else{
            System.out.println("You are not a student!");
        }
        //We will do string and object later on!
        //we enclose string in double quotes!!
        //and char in single quotes
        String name="Manan Vashist";
        System.out.println("Hello this work is of "+ name);//this is basically concatentaion

        String food="PIZZA";
        System.out.println("Myfavourite food is: "+food);

        //Now combining different variables!!
        System.out.println("My name is "+ name + "and i like "+food);
        
        
        
}
}
