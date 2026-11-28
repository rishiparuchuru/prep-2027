//https://leetcode.com/problems/minimum-operations-to-make-array-sum-divisible-by-k/?envType=problem-list-v2&envId=array


class Solution {
    public int minOperations(int[] nums, int k) {
        int sum=0;
        for(int i:nums){
            sum+=i;
        }
        return sum%k;
    }
}