import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        int first=0;
        int second=1;
        System.out.print("How many fibboncci numbers you want to know?  ");
        Scanner input= new Scanner(System.in);
        int count=input.nextInt();
        for(int i=1;i<=count;i++){
            System.out.print(first+" ");
            int result=first+second;
            first=second;
            second=result;
        }
        input.close();
    }
}
