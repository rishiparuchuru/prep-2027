//https://leetcode.com/problems/how-many-numbers-are-smaller-than-the-current-number/description/
public class LC1365_Smallerthancurr {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int[] dup=new int[nums.length];
        int[] count=new int[101];
        for(int n:nums){
            count[n]++;
        }
        for(int i=1;i<101;i++){
            count[i]+=count[i-1];    
        }for(int i=0;i<dup.length;i++){
            dup[i]=nums[i]==0?0:count[nums[i]-1];
        }
        
    return dup;
}

}
