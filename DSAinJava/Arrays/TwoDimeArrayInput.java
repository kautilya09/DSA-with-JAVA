import java.util.Scanner;

public class TwoDimeArrayInput {
    public static void main(String[] args) {
        int[][] arr=new int[3][3];
        Scanner input=new Scanner(System.in);
        System.out.println("Enter Elements of the 2D array 3X3 Matrix");
        for(int i=0; i<3;i++){
            for(int j=0; j<3;j++){
                arr[i][j]=input.nextInt();
            }
        }
        System.out.println("the matrix is: ");
        for(int[] sub: arr){
            for(int num: sub){
                System.out.print(num+" ");
            }
            System.out.println();
        }
        input.close();

    }
}
