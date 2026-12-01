public class LC2011_Valueafteroprtns {
    @SuppressWarnings("ConvertToStringSwitch")
    public int finalValueAfterOperations(String[] operations) {
        int x=0;
        for(String s:operations){
            if(s.equals("X++")){
                x++;
            }else if(s.equals("++X")){
                ++x;
            }
            else if(s.equals("--X")){
                --x;
            }else{
                x--;
            }
        }

        return x;
    }

}
