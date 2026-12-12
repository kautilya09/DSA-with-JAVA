// Q: Find a target element in a rotated sorted array!
// Approach-1:
/*              STEP 1: Find the pivot in the array(the largest number in the array), because after that only our normal array will start!
                STEP 2: Pivot element will be found when:-
                                                        case 1 : mid>mid+1 return mid
                                                        case 2 : mid<mid-1 return mid-1
                                                        case 3 : start>mid end=mid-1
                                                        case 4 : start<mid start=mid+1
                STEP 3: Apply binary search in the sorted array from start to pivot and then apply binary search in the sorted array from pivot+1 to end of the array! 

                This solution only works for distinct values in the array

                for Duplicate values:
                    the worst case can be start=mid=end. for example: normal array={2,2,2,2,9}
                        2 left rotated array={2,9,2,2,2}
                    if(start==mid && mid==end){
                        start++;
                        mid--;
                    }

*/
public class leetcode33 {
    public static void main(String[] args) {
        /*
        Rotation in array for a normal sorted array: {0,1,2,3,4,5,6,7}
        1 left-rotation looks like -> 7,0,1,2,3,4,5,6
        2 left-rotation looks like -> 6,7,0,1,2,3,4,5
        3 left-rotation looks like -> 5,6,7,0,1,2,3,4
        .
        .
        .
        and So on!
         */
        int[] nums={3,1,2,2,5};
        int target=1;
        System.out.println(search(nums, target));
    }

    static int search(int[] nums, int target){
        int start=0;
        int end=nums.length-1;
        int peekindex=searchPeekWithDuplicates(nums, start, end);
        if(binarySearch(nums, target, start, peekindex)==-1){
            return binarySearch(nums, target, peekindex+1, end);
        }
        return binarySearch(nums, target, start, peekindex);

    }

    static int searchPeek(int[] arr, int start, int end){
        while(start<=end){
             int mid=start+(end-start)/2;
             if(mid<end && (arr[mid]>arr[mid+1])){
                return mid;
             }
             if(mid>start && (arr[mid]<arr[mid-1])){
                return mid-1;
             }
             if(arr[start]>arr[mid]){
                end=mid-1;
             }
             else{
                start=mid+1;
             }
        }
        return -1;
    }

    static int searchPeekWithDuplicates(int[] arr, int start, int end){
        while(start<=end){
             int mid=start+(end-start)/2;
             if(mid<end && (arr[mid]>arr[mid+1])){
                return mid;
             }
             if(mid>start && (arr[mid]<arr[mid-1])){
                return mid-1;
             }
             if(arr[mid]==arr[start] && arr[mid]==arr[end]){
                if(arr[start]>arr[start+1]){
                    return start;
                }
                start++;
                if(arr[end]<arr[end-1]){
                    return end-1;
                }
                end--;
             }
             else if(arr[start]<arr[mid] || (arr[start]==arr[mid] && arr[mid]>arr[end])){
                start=mid+1;
             }
             else{
                end=mid-1;
             }
        }
        return -1;
    }

    static int binarySearch(int[] arr, int target, int start, int end){
        while(start<=end){
             int mid=start+(end-start)/2;
             if(arr[mid]==target){
                return mid;
             }
             else if(arr[mid]<target){
                start=mid+1;
             }
             else{
                end=mid-1; 
             }
        }
        return -1;
    }

}
