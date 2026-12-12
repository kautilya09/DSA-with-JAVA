import java.util.Arrays;
// Matrix has to be sorted in row-wise and column-wise sorted!

/*
    CASE 1: if the element == target: answer found!
    CASE 2: else if element < target: row++; 
    CASE 3: else: col--;
*/
public class optimisedSearchinTwoDimensionalArray {
    public static void main(String[] args) {
        int[][] nums={
            /*
            The lowerBound in the matrix is the element at index [row,0]

            As the matrix is sorted row-wise and column wise, we'll check if the target is less than upperBound or greater than upperBound.

            Here, the upper bound is the element at the last index of that row. 
            if target < upperBound:
                col--;
            else if target > lowerBound:
                row++
            */
            {10, 20, 30, 40},
            {15, 25, 35, 45},
            {28, 29, 37, 49},
            {33, 34, 38, 50}
        };
        int target=37;
        System.out.println(Arrays.toString(search(nums, target)));
    }

    static int[] search(int[][] nums, int target){
        int row=0;
        int col=nums.length-1;
        while(col>=0 && row<nums.length){
            if(nums[row][col]>target){
                col--;
            }
            else if(nums[row][col]<target){
                row++;
            }
            else{
                return new int[] {row,col};
            }
        }
        return new int[] {-1,-1};
    }
}
