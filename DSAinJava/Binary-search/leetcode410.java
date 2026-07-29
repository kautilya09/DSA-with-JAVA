// Q: Split array Largest Sum
/* Explanation of the Problem:
    Example 1:
        Input: nums = [7,2,5,10,8], k = 2
        Output: 18
        Explanation: There are four ways to split nums into two subarrays.
        The best way is to split it into [7,2,5] and [10,8], where the largest sum among the two subarrays is only 18.

    Example 2:
    Input: nums = [1,2,3,4,5], k = 2
    Output: 9
    Explanation: There are four ways to split nums into two subarrays.
    The best way is to split it into [1,2,3] and [4,5], where the largest sum among the two subarrays is only 9.

How to approach the question?
Ask questions to make estimates like...
    Case 1: 
        Minimum number of sub arrays for any array: 1

        In this case, largest sum will be equal to the sum of the completee array.


    Case 2:
        Maximum number of sub arrays for any array: n i.e. number of elements in the array.

        how many cases exist where we divide an array of length 'n' into 'n' pieces: 1

        In this case, the largest sum of the sub arrays will be equal to the maximum value in the array.
        
    
    Maximum value of answer:
        ansMax=Case 1 i.e. in 1 sub array of length 'n', sum of all values in the array will be the answer and simultaneously the largest answer possible!!

    Minimum value of answer:
        ansMin=Case 2 i.e. in 'n' sub arrays of length 1, maximum valued element will be the answer and simultaneously the smallest answer possible!!

    Now, I have a range of answer i.e. [ansMin, ansMax]
        int start=ansMin
        int end=ansMax
        int mid;
        while(start<=end):
            evaluate mid=(start+end)/2
            if sum of sub array exceeds mid, append next elements to a new sub array
            else append to the same sub array

            check if pieces<=k:
                end=mid;
            else:
                start=mid+1;
        
        return mid;

*/

public class leetcode410{
    public static void main(String[] args) {
        int[] nums={7,2,5,10,8};
        int k=2;
        System.out.println(solution(nums, k));
    }

    static int solution(int[] nums, int k){
        int start=0;
        int end=0;
        for(int i=0;i<nums.length;i++){
            start=Math.max(start, nums[i]); // This will contain maximum value in the array.
            end+=nums[i]; //this will contain the sum of entire array.
        }  
        while(start<end){
            int mid=start+(end-start)/2;
            int sum=0;
            int pieces=1;
            for(int num: nums){
                if((sum+num)>mid){
                    sum=num;
                    pieces++;
                }
                else{
                    sum+=num;
                }
            }
            if(pieces<=k){
                end=mid;
            }
            else{
                start=mid+1;
            }

        }
        return start; // here, start=end, therefore return either start or end!
    }

}