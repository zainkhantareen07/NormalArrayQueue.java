import java.util.Scanner;

public class LAB1TASK2 {
    public static void main (String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.println("plz enter any number:" );
        int num1 = sc.nextInt();
        int factorial = 1;
        for (int i=0; int <= num1; i++){
            factorial = factorial * i;
        }
        System,.out.println("factorial of " + num1 + "is " + factorial);
    }
}