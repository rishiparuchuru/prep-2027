//https://leetcode.com/problems/remove-duplicates-from-sorted-array/description/?envType=problem-list-v2&envId=array
public class LC26_RemoveDuplicates {
    public int removeDuplicates(int[] nums) {
        int ind=1;
        int l=nums.length;
        for(int i=1;i<nums.length;i++){
            if(nums[i]!=nums[i-1]){
                nums[ind++]=nums[i];
            }
        }
        return ind;
    }
}

