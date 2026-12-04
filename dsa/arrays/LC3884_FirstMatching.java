//https://leetcode.com/problems/first-matching-character-from-both-ends/description/
public class LC3884_FirstMatching {
    public int firstMatchingIndex(String s) {
        int l=s.length();       
        for(int i=0;i<=l/2;i++){
            if(s.charAt(i)==s.charAt(l-i-1)){
                return i;
            }
        }
        return -1;
    }
}

