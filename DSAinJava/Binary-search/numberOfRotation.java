// Q: Find the number of rotation in a sorted array.
// Approach: As we know, the array is sorted and the largest element in the array should have been at the end index of array. Therefore, whatever might be the index of peek element, thr rotation count will be peekIndex+1
public class numberOfRotation {
    public static void main(String[] args) {
        int[] nums={0,1,2,4,5,6,7};
        System.out.println(findRotation(nums));
    }   
    
    static int findPivot(int[] arr){
        int start=0;
        int end=arr.length-1;
        while(start<end){
            int mid=start+(end-start)/2;
            if(arr[mid]<arr[mid+1]){
                start=mid+1;
            }
            else{
                end=mid;
            }
        }
        return start+1;
    }
}
