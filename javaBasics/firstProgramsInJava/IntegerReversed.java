import java.util.Scanner;

public class IntegerReversed {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.print("Input the number to be reversed ");
        int num=input.nextInt();
        int reversedNum=0;
        while(num>0){
            int digit=num%10;
            reversedNum=reversedNum*10+digit;
            num=num/10;
        }
        System.out.println("The reversed value is " + reversedNum);
        input.close();
    }
}
