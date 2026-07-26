import java.util.ArrayList;
//Q: Count the number of numbers with the even digits
public class leetcode1295 {
    public int findNumbers(int[] nums) {
        ArrayList<Integer> evenDigitNums=new ArrayList<>();
        for(int num: nums){
            int count=0;
            while(num!=0){
                num=num/10;
                count++;
            }
            if(count%2==0){
                evenDigitNums.add(num);
            }
        }
        return evenDigitNums.size();
    }
}
