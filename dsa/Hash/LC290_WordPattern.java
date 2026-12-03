//https://leetcode.com/problems/word-pattern/
import java.util.HashMap;
import java.util.Map;

public class LC290_WordPattern {
    public boolean wordPattern(String pattern, String s) {
        String[] words=s.split(" ");
        Map<Character,String> cword=new HashMap<>();
        Map<String,Character> wchar=new HashMap<>();
        if(pattern.length()!=words.length){
            return false;
        }
        for(int i=0;i<pattern.length();i++){
            char c=pattern.charAt(i);
            String w=words[i];
            if(cword.containsKey(c)){
                if(!cword.get(c).equals(w)){
                    return false;
                }
            }
            if(wchar.containsKey(w)){
                if(!wchar.get(w).equals(c)){
                    return false;
                }
            }

            cword.put(c,w);
            wchar.put(w,c);
        }



        return true;
    }
    public static void main(String[] args) {
        LC290_WordPattern obj=new LC290_WordPattern();
        String pattern="abba";
        String s="dog cat ct dog";
        System.out.println(obj.wordPattern(pattern,s));
    }
}

