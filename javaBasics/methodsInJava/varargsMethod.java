package javaBasics.methodsInJava; 

public class varargsMethod {
    public static void main(String[] args){
        int x=sum(2, 4, 5, 7);
        System.out.print(x);

    }

    static int sum(int a,int b,int ...nums){ // variable argument can only be mentioned in the end in arguments/parameters
        int sum=0;

        for(int i=0; i<nums.length; i++){
            sum=sum+nums[i];
        }
        return sum;
    }
}
