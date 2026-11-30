//https://leetcode.com/problems/number-of-good-pairs/?envType=problem-list-v2&envId=counting
public class LC1512_Numberofgoodparis {
    public int numIdenticalPairs(int[] nums) {
        int c=0;
        for(int i=0;i<nums.length-1;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]==nums[j]){
                    c++;
                }
            }
        }
        return c;
    }
}

