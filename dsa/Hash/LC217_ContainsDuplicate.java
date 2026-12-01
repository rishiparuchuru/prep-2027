//https://leetcode.com/problems/contains-duplicate/
import java.util.HashMap;
import java.util.Map;

public class LC217_ContainsDuplicate {
    public boolean containsDuplicate(int[] nums) {
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
                return true;
            }
            map.put(nums[i],i);
        }




        return false;
    }
}
/*public boolean containsDuplicate(int[] nums) {
    Set<Integer> seen = new HashSet<>();
    for (int num : nums) {
        if (!seen.add(num)) { // returns false if 'num' is already in the set
            return true;
        }
    }
    return false;
} */
