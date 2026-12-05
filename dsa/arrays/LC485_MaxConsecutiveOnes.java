//https://leetcode.com/problems/max-consecutive-ones/
public class LC485_MaxConsecutiveOnes {
    public int findMaxConsecutiveOnes(int[] nums) {
        int l=0;
        int maxl=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==1){
                l++;
            }
            else{
                l=0;
            }
            if(maxl<l){
                maxl=l;
            }
        }
        return maxl;
    }
}

