package introduction;
import java.util.*;
/*Reverse a number */
/* 
public class intro {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        while(n>0){
            int dig = n%10;
            n=n/10;
            System.out.println(dig);
        }


    }
    
}
    */
// grading System

/*public class intro {
    public static void main(String[] args) {
        int score = 85;

        if (score >= 0 && score <= 100) {
            // Nested else-if ladder runs only for valid scores
            if (score >= 90) {
                System.out.println("Grade: A");
            } else if (score >= 75) {
                System.out.println("Grade: B");
            } else if (score >= 60) {
                System.out.println("Grade: C");
            } else {
                System.out.println("Grade: Fail");
            }
        } else {
            System.out.println("Invalid score. Enter a value between 0 and 100.");
        }
    }
}*/

// gcd 
public class intro{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();

        while(n1%n2!=0){
            int rem = n1%n2;
            System.out.println(rem);
        }
    }
}

