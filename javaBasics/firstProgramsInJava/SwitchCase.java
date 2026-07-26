import java.util.Scanner;

public class SwitchCase {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("What fruit do you like?");
        String fruit=input.next();
        // switch (fruit) {
        //     case "Mango":
        //         System.out.print("King of fruits");
        //         break;
        //     case "Apple":
        //         System.out.print("Healthy fruit");
        //         break;
        //     case "Grapes":
        //         System.out.print("Small Round fruit");
        //     default:
        //         System.out.print("Type a valid fruit name!");
        //         break;
        // }
        //output
        /*
         What fruit do you like?
         Mango
         King of fruits


         What fruit do you like?
         Apple
         Healthy fruit
        */

        //enhanced switch
        switch(fruit){
            case "Mango" -> System.out.println("King of Fruits");
            case "Apple" -> System.out.println("Healthy Fruit");
            default -> System.out.println("Type a valid fruit name!");
        }

        input.close();
    }
}
