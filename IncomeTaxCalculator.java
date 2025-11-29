import java.util.Scanner;

/**
 * Write a description of class IncomeTaxCalculator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class IncomeTaxCalculator
{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter annual income (in NPR) ");
        double income = input.nextDouble();
        double tax ;
        
        if (income <= 500000){
            tax = income * 0.01;
        }
        else if (income <= 700000) {
            tax = 5000 + (income - 500000) * 0.10;
        }
        else if (income <= 1000000) {
            tax = 15000 + (income - 700000) * 0.20;
        }
        else if (income <= 2000000) {
            tax = 35000 + (income - 1000000) * 0.30;
        }
        else if (income <= 5000000) {
            tax = 335000 + (income - 2000000) * 0.36;
        }
        else { 
            tax = 1135000 + (income - 5000000) * 0.39;
        
        }
        System.out.println("Annual Income = NPR " + income);
        System.out.println("Total Tax Payable = NPR " + tax);  

        }
    }