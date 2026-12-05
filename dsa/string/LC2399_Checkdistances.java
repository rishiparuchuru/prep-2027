//https://leetcode.com/problems/check-distances-between-same-letters/

public class LC2399_Checkdistances {
    public boolean checkDistances(String s, int[] distance) {
        for(char c:s.toCharArray()){
            int a=s.indexOf(c);
            int b=s.lastIndexOf(c);
            if(a==b){
                 continue;
            }
            if(distance[c-'a']!=(b-a-1)){
                return false;
            }
        }
        return true;
    }
}

