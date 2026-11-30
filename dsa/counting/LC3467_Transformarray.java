//https://leetcode.com/problems/transform-array-by-parity/?envType=problem-list-v2&envId=counting
import java.util.Arrays;

public class LC3467_Transformarray {
    public int[] transformArray(int[] nums) {
        int[] arr=new int[nums.length];
        Arrays.fill(arr,1);
        int j=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]%2==0){
                arr[j++]=0;
            }
        }
        return arr;
    }
}

