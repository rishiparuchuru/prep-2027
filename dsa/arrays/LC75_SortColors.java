public class LC75_SortColors {
    public void sortColors(int[] nums) {
        int a;
        for(int i=0;i<nums.length;i++){
            for(int j=0;j<nums.length;j++){
                if(nums[i]<nums[j]){
                    a=nums[i];
                    nums[i]=nums[j];
                    nums[j]=a;
                }
            }
        }
        System.out.print(nums);
    }

}
