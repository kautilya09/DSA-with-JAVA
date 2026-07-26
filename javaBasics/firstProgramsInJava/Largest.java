import java.util.Scanner;

public class Largest {
    public static void main(String[] args) {
        //largest of 3 numbers
        Scanner input=new Scanner(System.in);
        int a=input.nextInt();
        int b=input.nextInt();
        int c=input.nextInt();

        int Largest=a;

        if(Largest<b){
            Largest=b;
        }
        if(Largest<c){
            Largest=c;
        }
        System.out.println(Largest);
        input.close();
    }
}
