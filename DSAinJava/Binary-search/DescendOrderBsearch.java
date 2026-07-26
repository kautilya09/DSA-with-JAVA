import java.util.Arrays;

public class DescendOrderBsearch {
    public static void main(String[] args) {
        int[] nums={100, 97, 96, 93, 91, 88, 81, 77, 66, 50, 43, 37, 1};
        int target=77;
        int index=descendingBsearch(nums, target);
        if(index==-1) System.err.println("Element not found in the array");
        else System.err.println("Element found at " + index + " index in the array: \n" + Arrays.toString(nums));
    }
    static int descendingBsearch(int[] arr, int target){
        if(arr.length==0) return -1;
        int start=0;
        int end=arr.length-1;
        while(start<=end){
            // int mid=(start+end)/2;it's really dangerous because if the values of start and end are very large i.e. sum of start and end might get out of the range of integers. Therefore a better approach to find the sum is to add start and (end-start)/2
            int mid = start+(end-start)/2;
            if(arr[mid]<target){
                end=mid-1;
            }
            else if(arr[mid]==target){
                return mid;
            }
            else{
                start=mid+1;
            }
        }
        return -1;
    }
}
