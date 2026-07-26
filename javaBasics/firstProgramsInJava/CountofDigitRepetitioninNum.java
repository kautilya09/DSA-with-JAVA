import java.util.Scanner;

public class CountofDigitRepetitioninNum {
    public static void main(String[] args) {
        int count=0;
        System.out.print("Input the Number: ");
        Scanner input=new Scanner(System.in);
        int num=input.nextInt();
        while(num>0){
            int digit=num%10;
            if(digit == 7) count++;
            num=num/10;
        }
        System.out.println("No. of 7's in the given number is "+ count);
        input.close();

        /*
        Input the Number: 27271747
        No. of 7's in the given number is 4 

        Input the Number: 180
        No. of 7's in the given number is 0     
        */

    }
}
