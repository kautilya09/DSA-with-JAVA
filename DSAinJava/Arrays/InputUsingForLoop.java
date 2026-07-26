import java.util.Scanner;
public class InputUsingForLoop{
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("How many elements are needed to be input?");
        int lengthArr=input.nextInt();
        int arr[] = new int[lengthArr];
        System.out.println("input element: ");// input using for loop
        for(int i=0;i<lengthArr; i++){
            arr[i]=input.nextInt();
        }
        input.close();

        System.out.println("The final array is: "); //output using for each loop
        for(int num: arr){ //for each num in arr
            System.out.print(num +" "); //print num
        }
    }
}