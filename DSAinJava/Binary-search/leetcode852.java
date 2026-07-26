// Q: find peek in mountain array
public class leetcode852 {
    public static void main(String[] args) {
        int[] arr={0, 1, 0};
        System.out.println(searchPeek(arr));
    }

    static int searchPeek(int[] arr){
        int start=0;
        int end=arr.length-1;
        int indexMax=-1;
        while(start<=end){
             int mid=start+(end-start)/2;
             if(arr[mid]>arr[mid+1] && arr[mid]>arr[mid-1]){
               indexMax=mid;
               break;
             }
             else if(arr[mid]<arr[mid+1]){
                start=mid+1;
             }
             else if(arr[mid]>arr[mid+1]){
                end=mid-1;
             }
        }
        return indexMax;
    }
    
}
