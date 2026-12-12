import java.util.Arrays;
public class binarySearchinTwoDMatrix {
    public static void main(String[] args) {
        int[][] nums={
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 16}
        };
        int[] answer=search(nums, 1);
        System.out.println("Coordinates found:"+ Arrays.toString(answer));
        int[] answer3=search(nums, 11);
        System.out.println("Coordinates found:"+ Arrays.toString(answer3));
    }
    static int[] binarySearch(int[][] matrix, int row, int colStart, int colEnd, int target){
        while(colStart<=colEnd){
            int mid=colStart+(colEnd-colStart)/2;
            if(matrix[row][mid]==target){
                return new int[]{row, mid};
            }
            else if(matrix[row][mid]<target){
                colStart=mid+1;
            }
            else{
                colEnd=mid-1;
            }
        }
        return new int[] {-1,-1};
    }
    static int[] search(int[][] matrix, int target){
        int rows=matrix.length;
        int cols=matrix[0].length;
        
        if (rows==1){
            return binarySearch(matrix, 0, 0, cols-1, target);
        }
        /*
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 16}
            target=1
        */
        int rowStart=0;
        int rowEnd=rows-1;
        int colMid=(cols-1)/2;

        //run the loop till the 2 rows remain!
        while (rowStart<(rowEnd-1)){ // while the condition is true there will be more than 2 rows remaining
            int rowMid=rowStart+(rowEnd-rowStart)/2;
            if(matrix[rowMid][colMid]==target){
                return new int[] {rowMid,colMid};
            }
            else if(matrix[rowMid][colMid]<target){
                rowStart=rowMid;
            }
            else{
                rowEnd=rowMid;
            }
        }

        // Now we have two rows 
        // Check whether the Target is in the middle column of the 2 rows
        if(matrix[rowStart][colMid]==target){
            return new int[] {rowStart, colMid};
        }
        if(matrix[rowStart+1][colMid]==target){
            return new int[]{rowStart+1,colMid};
        }

        // Search in 1st half
        if(target<=matrix[rowStart][colMid-1]){
            return binarySearch(matrix, rowStart, 0, colMid-1, target);
        }
        // Search in 2nd half
        if((target>=matrix[rowStart][colMid+1]) && (target<=matrix[rowStart][cols-1])){
            return binarySearch(matrix, rowStart, colMid+1, cols-1, target);
        }
        // Search in 3rd half
        if(target<matrix[rowStart+1][colMid-1]){
            return binarySearch(matrix, rowStart+1, 0, colMid-1, target);
        }
        // Search in 4th half
        else{
            return binarySearch(matrix, rowStart+1, colMid+1, cols-1, target);
        }
    }
}
