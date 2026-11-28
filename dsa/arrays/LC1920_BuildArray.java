//https://leetcode.com/problems/build-array-from-permutation/?envType=problem-list-v2&envId=array
class Solution {
    public int[] buildArray(int[] nums) {
        int[] arr=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            arr[i]=nums[nums[i]];
        }
        return arr;
    }
}