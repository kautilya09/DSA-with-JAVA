import java.util.Arrays;

public class Searchin2DArray {
    public static void main(String[] args) {
        int[][] arr={
            {1, 4, 7},
            {2, 3, 5, 9, 8},
            {11, 13, 6, 10}
        };

        int target=13;
        int[] ans=search2D(arr, target);
        System.out.println(Arrays.toString(ans));
    }
    static int[] search2D(int[][] arr, int target){
        for (int row = 0; row < arr.length; row++) {
            for(int col=0; col<arr[row].length; col++){
                if(arr[row][col]==target){
                    return new int[]{row, col};
                }
            }
        }
        return new int[]{-1, -1};
    }
}
