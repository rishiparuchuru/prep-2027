//https://leetcode.com/problems/maximum-average-subarray-i/
public class LC643_MaxAvgSubarray {
    public double findMaxAverage(int[] nums, int k) {
        int msum=0;
        for(int i=0;i<k;i++){
            msum+=nums[i];
        }
        int ans=msum;
        for(int i=k;i<nums.length;i++){
            msum+=nums[i];
            msum-=nums[i-k];
            ans=Math.max(msum,ans);

        }
        return  (double) ans/k;
    }
}

