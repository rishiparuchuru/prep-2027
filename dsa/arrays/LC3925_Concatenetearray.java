//https://leetcode.com/problems/concatenate-array-with-reverse/?envType=problem-list-v2&envId=array
class Solution {
    public int[] concatWithReverse(int[] nums) {
        int l=nums.length;
        int[] arr=new int[2*l];
        int last=2*l-1;
        for(int i=0;i<l;i++){
            arr[i]=nums[i];
            arr[last-i]=nums[i];
        }
        return arr;
    }
}