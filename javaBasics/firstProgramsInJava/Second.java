import java.util.Scanner;

public class Second {
    //input and output using Scanner class
    public static void main(String[] args) {
        System.out.println("Hey, How are you?");
        Scanner input=new Scanner(System.in);
        String response=input.nextLine();
        System.out.println(response);
        input.close();
    }
}
