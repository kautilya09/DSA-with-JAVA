// Q: Find target in mountain array and return minimum index of an target if present twice(not adjacent, but the index in the uphill side of the array)
// Approach: Firstly find the peak target index in the array and then, search for target in 1st half and then in second half using binary search
public class leetcode1095 {
    public static void main(String[] args) {
        int[] mountainArr={1,5,2};
        int target=2;
        System.out.println(findInMountainArray(target, mountainArr));
    }

    static int findInMountainArray(int target, int[] mountainArr) {
        int start=0;
        int end=mountainArr.length-1;
        int peekIndex=searchPeek(mountainArr, start, end);
        int resultinFirstHalf=binarySearch(mountainArr, target, start, peekIndex);

        if(resultinFirstHalf==-1){

            return binarySearch(mountainArr, target, peekIndex+1, end);
        }
        return resultinFirstHalf;
    }

    static int searchPeek(int[] arr, int start, int end){
        while(start<end){
             int mid=start+(end-start)/2;
             if(arr[mid]<arr[mid+1]){
                start=mid+1;
             }
             else{
                end=mid;
             }
        }
        System.out.println("search Peek complete!");
        return start;
    }

    static int binarySearch(int[] arr, int target, int start, int end){
        boolean isAscend=arr[start]<arr[end];
        while(start<=end){
             int mid=start+(end-start)/2;
             if(arr[mid]==target) return mid;
             else{
                if(isAscend){
                    if(arr[mid]<target){
                        start=mid+1;
                    }
                    else{
                        end=mid-1;
                    }
                }
                else{
                    if(arr[mid]<target){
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
