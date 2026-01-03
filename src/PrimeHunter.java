import java.util.Scanner;

public class PrimeHunter {
    public static void main(String[] args) {
        //Check if a number is prime.
        //•	Print all prime numbers between 1 and 100
        for(int i=2;i<100;i++){
            if(isPrime(i)){
                System.out.println(i+" is Prime number");
            }
        }
    }

    public static boolean isPrime(int n){
        for(int i=2; i<n;i++){
            if(n%i == 0){
                return false;
            }
        }
        return true;
    }
}
