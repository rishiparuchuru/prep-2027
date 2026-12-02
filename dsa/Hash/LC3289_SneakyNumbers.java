//https://leetcode.com/problems/the-two-sneaky-numbers-of-digitville/?envType=problem-list-v2&envId=hash-table
public class LC3289_SneakyNumbers {
    public int[] getSneakyNumbers(int[] nums) {
        int[] arr=new int[nums.length];
        int i=0;
        int[] ans=new int[2];
        for(int n:nums){
            arr[n]++;
        
            if(arr[n]>1){
            ans[i++]=n;
                 }   
        }
        return ans;

    }

}

