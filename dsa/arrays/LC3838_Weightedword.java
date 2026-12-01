public class LC3838_Weightedword {
    public String mapWordWeights(String[] words, int[] weights) {
        StringBuilder str=new StringBuilder();
        for(String s:words){
            int val=0;
            for(int i=0;i<s.length();i++){
                int ch=s.charAt(i)-'a';
                val+=weights[ch];
            }
            int mod=val%26;
            str.append((char) ('z'-mod));
        }
        return str.toString();
    }
}

