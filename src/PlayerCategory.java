import java.util.Scanner;

public class PlayerCategory {
    public static void main(String[] args){
        //Use if-else to check if a player’s score is:
        //•	Beginner (<50)
        //•	Intermediate (50–80)
        //•	Expert (>80)
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter score");
        int score = sc.nextInt();
        if(score <50){
            System.out.println("Beginner");
        }
        else if((score >=50) && (score <=80)){
            System.out.println("Intermediate");
        }
        else{
            System.out.println("Expert");
        }
    }
}
