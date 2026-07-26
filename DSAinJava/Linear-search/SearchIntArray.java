import java.util.Scanner;
public class SearchIntArray{
    public static void main(String[] args) {
        int size;
        int target;
        System.out.println("What is the size of array?");
        Scanner input=new Scanner(System.in); // Scanner class initialisation
        size=input.nextInt();// input of the size of array
        int[] arr= new int[size];// creating object of an integer array
        System.out.println("Enter the elements in array(One by One): ");
        for(int i=0;i<arr.length;i++){// taking input using for loop
            arr[i]=input.nextInt();
        }
        System.out.println("Input the element you want to find: ");
        target=input.nextInt();// asking for the element to be found
        int result=lSearch(arr, target); // calling lSearch method
        if(result==-1) System.out.println(target+" not found in the array"); // if result is -1 that means the element is not present in the array
        else System.out.println(target+" found at "+result+"th index of the array");// else tell the index at which element is present!
        input.close();// closing the Scanner object
    }
    static int lSearch(int[] arr,int target){
        if(arr.length==0){ // if there is not element in the array, then there is no target to be found!!
            return -1;
        }
        for(int index=0;index<arr.length;index++){// Otherwise traverse the array from start to end and compare each element with target
            int element=arr[index];
            if(target==element) return index;// if target and element in the array values matched return the index
        }   
        return -1;// if not found return -1 (beacuse -1 index does not exist in java!)
    }
}