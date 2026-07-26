// Q: Find the next Greatest Letter
// Apply binary search, if you find the target element-> compare the adjacent elements to check if they are same for the very reason that we need next greatest letter rather than the target element(ceiling>target only). and then return the index next to the target element.
public class leetcode744 {
    public static void main(String[] args) {
        char[] letters={'e','e','e','e','e','e','n','n','n','n'};
        char target='e';
        char result=nextGreatestLetter(letters, target);
        System.out.println(result);
    }   
    static char nextGreatestLetter(char[] letters, char target){
        int start=0;
        int end=letters.length-1;
        if(target>=letters[end]) return letters[0];
        while(start<=end){
            int mid=start+(end-start)/2;
            if(letters[mid]==target){
                while(letters[mid]==letters[mid+1]){
                    mid++;
                }
                return letters[mid+1];
            }
            else if(letters[mid]<target){
                start=mid+1;
            }
            else{
                end=mid-1;
            }
        }
        return letters[start];
    }
}
