package DSAinJava.Sorting;

import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args){
        int[] arr={1,4,3,2,5};
        Bubble(arr);
    }
    static void Bubble(int[] arr){
        boolean swapped;
        for(int i=0; i<arr.length; i++){
            swapped=false;
            for(int j=1; j<arr.length-i; j++){
                if(arr[j-1]>arr[j]){
                    int temp=arr[j];
                    arr[j]=arr[j-1];
                    arr[j-1]=temp;
                    swapped=true;
                }
            }
            if(!swapped){
                break;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
