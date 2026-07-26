import java.util.Arrays;
public class orderAgnosticBS {
    public static void main(String[] args) {
        int[] nums={1, 3, 4, 7, 8, 11, 14, 15, 21, 27, 30, 34, 37, 50, 56, 61, 69, 71, 72, 74, 77};
        int target=77;
        int index=OrderAbinarySearch(nums, target);
        if(index==-1) System.err.println("Element not found in the array");
        else System.err.println("Element found at " + index + " index in the array: \n" + Arrays.toString(nums));
    }
    static int OrderAbinarySearch(int[] arr, int element){
        if(arr.length==0) return -1;
        int start=0;
        int end=arr.length-1;
        boolean isAscend=arr[start]<arr[end];
        while(start<=end){
            int mid=start+(end-start)/2;
            if(arr[mid]==element) return mid;
            else{
                if(isAscend){
                    if(arr[mid]<element){
                        start=mid+1;
                    }
                    else{
                        end=mid-1;
                    }
                }
                else{
                    if(arr[mid]<element){
                        end=mid-1;
                    }
                    else{
                        start=mid+1;
                    }
                }
            }
        }
        return -1;
    }
}
