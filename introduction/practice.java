package introduction;
import java.util.Scanner;

public class practice {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
//factorial problem;
/* 

        int n = sc.nextInt();
        for(int i = 0;i<n+1;i++){
            if (i==n){
                System.out.println("factorial of n is:"+i*i);
            }
        }*/
// Average of N numbers

        int n= sc.nextInt();

        for(int i=1;i<n+1;i++){
            int sum = i+i;
            int avarge = sum/n;
            if (i==n){
                System.out.println(avarge);
            }
        }
    }
}
