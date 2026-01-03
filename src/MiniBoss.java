public class MiniBoss {
    public static void main(String[] args) {
        //•	Print numbers from 1 to 100 using a loop
        //•	Replace multiples of 3 with "JAVA"

        for(int i=1;i<=100;i++){
            if(i % 3 == 0){
                System.out.println("JAVA");
            }
            else{
                System.out.println(i);
            }
        }
    }
}
