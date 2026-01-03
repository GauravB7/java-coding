import java.util.Scanner;

public class GoldCounter {
    public static void main(String[] args) {
        //Find the sum of numbers from 1 to N.
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the number");
        int num = sc.nextInt();
        int sum=0;
        for(int i=1;i<=num;i++){
            sum+=i;
        }
        System.out.println("Sum of numbers from 1 to "+num+" is "+sum);
    }
}
