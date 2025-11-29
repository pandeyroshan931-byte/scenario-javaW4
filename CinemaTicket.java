import java.util.Scanner;

/**
 * Write a description of class CinemaTicket here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CinemaTicket
{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.println("Enter age group (child/adult/senior) ");
    String age = input.next();
    System.out.println("Enter movie language (nepali/hindi/english) ");
    String lang = input.next();
    System.out.println("Student (y/n) ");
    char student = input.next().charAt(0);
    System.out.println("Festival day (y/n) ");
    char festival = input.next().charAt(0);
    double price;
    if(age.equals("child")){
    price = 150;
    
    }
    else if(age.equals( "adult"))
    {
        price = 250;
    }
    else if(age.equals( "senior"))
    {
        price = 200;
    }else{
        System.out.println("Invalid price ");
         return; 
    }
    
    if(lang.equals( "hindi"))
    {
   price = price + 50;
   }
   else if (lang.equals( "english"))
   {
    price = price + 100;
    }
     else if (lang.equals("nepali")){
     }
    else {
            System.out.println("Invalid language!");
     return;      
    }
     if (student == 'y') {
     price = price * 0.80;   
        }
        if (festival == 'y') {
        price = price * 0.85; 
        }
        System.out.println("Final Ticket Price = Rs. " + price);

}
}

