import java.util.Arrays;

public class ArrayQues {
    public static void main(String[] args) {
        int[] arr={23, 13, 5, 6, 35, 60};

        System.out.println("Original array: "+Arrays.toString(arr)); //we use .toString() method of the class Arrays in order to convert that array to a String, the reason for conversion is that java print statement is not able to process different datatypes while printing and throws anamalous values. For example: System.out.println(int, float)
        System.out.println("Array after swapping is: "+Arrays.toString(swap(arr,1,5)));
        System.out.println("Maximum Element in the array is: "+maxElement(arr));
        System.out.print("Reversed array is: "+Arrays.toString(reverseArray(arr)));
    }


    //Q1: swap elements
    static int[] swap(int[] arr, int index1, int index2){
        int temp=arr[index1];
        arr[index1]=arr[index2];
        arr[index2]=temp;
        return arr;
    }


    //Q2: find Maximum element in array
    static int maxElement(int[] arr){
        int max=0;
        for(int num: arr){
            if(num>max){
                max=num;
            }
        }
        return max;
    }


    //Q3: Reverse the array
    static int[] reverseArray(int[] arr){
        int start=0;
        int end=arr.length-1;
        while(start<end){
            arr=swap(arr, start, end);
            start++;
            end--;
        }
        return arr;
    }
}
