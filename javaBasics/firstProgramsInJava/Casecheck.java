import java.util.Scanner;

public class Casecheck {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        char ch=input.next().trim().charAt(0);
        int range=ch;
        if(range>=65 && range<=90){
            System.out.println("The first character is uppercase");
        }
        else{
            System.out.println("The first character is lowercase");
        }
        input.close();
    }
}
