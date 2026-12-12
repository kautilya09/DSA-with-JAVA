import java.util.Arrays;
public class SelectionSort {
    public static void main(String[] args){
        int[] nums={5, 4, 3, 2, 1, 0, -1, -3};
        selection(nums);
        System.out.println(Arrays.toString(nums));
    }
    static void selection(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            int last=(arr.length-i)-1;
            int max=getMaxIndex(arr, 0, last);
            swap(arr, max, last);
        }
    }

    static void swap(int[] arr, int first, int second){
        int temp=arr[first];
        arr[first]=arr[second];
        arr[second]=temp;
    }

    static int getMaxIndex(int[] arr, int start, int last){
        int max=start;
        for (int i = 0; i <=last; i++) {
            if(arr[i]>arr[max]){
                max=i;
            }
        }
        return max;
    }
}
