import java.util.HashMap;
import java.util.Map;

public class LC771_JewelsAndStones {
    public int numJewelsInStones(String jewels, String stones) {
        Map<Character,Integer> map=new HashMap<>();
        for(char c:stones.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        int sol=0;
        for(char c:jewels.toCharArray()){
           sol+=map.getOrDefault(c,0);
        }
        return sol;
    }
}

