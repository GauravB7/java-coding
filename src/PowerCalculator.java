import java.util.Scanner;

public class PowerCalculator {
    public static void main(String[] args){
        //Take two integers and print their sum, difference, product, and quotient.
        Scanner sc = new Scanner(System.in);
        System.out.println("Please Enter two numbers");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        System.out.println("Sum of two numbers is "+(num1+num2));
        System.out.println("Difference of two numbers is "+(num1-num2));
        System.out.println("Product of two numbers is "+(num1*num2));
        System.out.println("Quotient of two numbers is "+(num1/num2));
        System.out.println("Remainder of two numbers is "+(num1 % num2));
    }
}
