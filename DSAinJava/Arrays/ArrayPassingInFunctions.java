import java.util.Arrays;

public class ArrayPassingInFunctions {
    public static void main(String[] args) {
        int[] num={3,12,4,6};
        System.out.println("Original array: "+Arrays.toString(num));
        change(num);
        System.out.println("New array after change() method exectution: "+Arrays.toString(num));
    }
    static void change(int[] arr){
        arr[0]=99;
    }
}
