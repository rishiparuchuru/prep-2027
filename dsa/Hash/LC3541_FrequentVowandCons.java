//https://leetcode.com/problems/find-most-frequent-vowel-and-consonant/?envType=problem-list-v2&envId=hash-table
import java.util.Arrays;

public class LC3541_FrequentVowandCons {
    
    public int maxFreqSum(String s) {
        int[] vowels=new int[5];
        String str="aeiou";
        int[] cons=new int[26];


        for(char c:s.toCharArray()){
            int ind=str.indexOf(c);
            if(ind!=-1){
            vowels[ind]++;
            }else{
                cons[c-'a']++;
            }
        }
        Arrays.sort(vowels);
        Arrays.sort(cons);
        return vowels[vowels.length-1]+cons[cons.length-1];
    }
}
    
    

/*Runtime
4
ms
Beats
38.27%
Memory
43.33
MB
Beats
60.51%
 */
/*class Solution {
    public int maxFreqSum(String s) {
        int[] ans=new int[26];
        int mv=0,mc=0;

        for(char c:s.toCharArray()){
            ans[c-'a']++;
        }
        for(int i=0;i<ans.length;i++){
            char ch=(char)('a'+i);
            if("aeiou".indexOf(ch)!=-1){
                mv=Math.max(ans[i],mv);
            }
            else{
                mc=Math.max(ans[i],mc);
            }
        }
        return mv+mc;
       
    }
} */