//https://leetcode.com/problems/find-words-containing-character/?envType=problem-list-v2&envId=array
import java.util.ArrayList;
import java.util.List;

public class LC2942_Wordcontainchar {
    public List<Integer> findWordsContaining(String[] words, char x) {
        List<Integer> list=new ArrayList<>();
        for(int i=0;i<words.length;i++){
            if(words[i].indexOf(x)!=-1){
                list.add(i);
            }
        }
        return list;
    }

}
//List<Integer> l=new ArrayList<>();
//indexOf();
