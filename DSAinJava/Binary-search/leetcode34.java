// Find first and Last Position of element in sorted array
// approach: apply binary search, but don't return the index-> if you want the start index of search range apply binary search to the left of the potential correct answer, else you search in rightward direction of potential correct answer.
import java.util.Arrays;
public class leetcode34 {
    public static void main(String[] args) {
        int[] nums={5,7,7,7,7,8,8,10};
        int target=7;
        int[] result=solution(nums, target);
        System.out.println(Arrays.toString(result));
    }

    static int[] solution(int[] nums, int target){
        int[] result={-1,-1};
        if(nums.length==0) return result;
        int start=bsearch(nums, target, true);
        int end=bsearch(nums, target, false);
        result[0]=start;
        result[1]=end;
        return result;
    }



    static int bsearch(int[] nums, int target, boolean findStartIndex){
        int answer=-1;
        int start=0;
        int end=nums.length-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(nums[mid]<target){
                start=mid+1;
            }
            else if(nums[mid]>target){
                end=mid-1;
            }
            else{
                answer=mid;
                if(findStartIndex){
                    end=mid-1;
                }
                else{
                    start=mid+1;
                }
            }
        }
        return answer;
    }
}
