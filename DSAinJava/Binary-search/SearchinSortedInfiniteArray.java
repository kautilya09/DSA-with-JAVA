public class SearchinSortedInfiniteArray{
    public static void main(String[] args) {
        int[] arr={3, 5, 7, 9, 10, 90, 100, 130, 140, 160, 170, 190, 200, 210, 240, 253, 256, 257, 300, 343, 500, 501, 505, 514, 550, 564, 570};

        int target=130;
        System.out.println(findAnswer(arr, target));

    }
    static int findAnswer(int[] arr, int target){
        int start=0;
        int end=1;
        while(target>arr[end]){
            int newStart=end+1;
            end=end+(end-start+1)*2;
            start=newStart;
        }
        return binarySearch(arr, target, start, end);
    }

    static int binarySearch(int[] arr, int target, int start, int end){
        while(start<=end){
             int mid=start+(end-start)/2;
             if(arr[mid]==target){
                return mid;
             }
             else if(arr[mid]>target){
                end=mid-1;
             }
             else{
                start=mid+1;
             }
        }
        return -1;
    }
}