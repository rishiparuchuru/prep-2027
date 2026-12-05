//https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/
import java.util.ArrayList;
import java.util.List;

public class LC448_Numbersdisappered {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> list=new ArrayList<>();
        int[] sol=new int[nums.length+1];
        for(int N:nums){
            sol[N]++;
        }
        for(int i=1;i<=nums.length;i++){
            if(sol[i]==0){
                list.add(i);
            }
        }
        return list;
       
    }

}
