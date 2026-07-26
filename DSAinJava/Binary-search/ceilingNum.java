import java.util.Arrays;
import java.util.Scanner;
public class ceilingNum {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int size;
        System.out.print("What is the length of array: ");
        size=input.nextInt();
        
        int[] nums=new int[size];
        for (int index = 0; index < size; index++) {
            System.out.print("Input the element at " + index + " index: ");
            nums[index]=input.nextInt();
        }
        System.out.print("What is the target element in the array: ");
        int target=input.nextInt();
        int ceiling=findCeiling(nums, target);
        if(ceiling==-1) System.out.println("There is no ceiling of the target element");
        else System.out.println("The ceiling of " + target + " is: " + nums[ceiling] + " from the array: " + Arrays.toString(nums));
        input.close();
    }

    static int findCeiling(int[] arr, int element){
        if(arr.length==0) return -1;
        int start=0;
        int end=arr.length-1;
        if(element>arr[end]) return -1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(arr[mid]<element){
                start=mid+1;
            }
            else if(arr[mid]>element){
                end=mid-1;
            }
            else{
                return mid+1;
            }
        }
        return start;
    }
}
