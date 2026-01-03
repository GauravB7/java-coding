import java.util.Scanner;

public class EvenOddPortal {
    public static void main(String[] args){
        //Check whether a given number is even or odd.
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the number");
        int num = sc.nextInt();
        if(num % 2 == 0){
            System.out.println("Given number is even number");
        }
        else{
            System.out.println("Given number is odd number");
        }

    }
}
