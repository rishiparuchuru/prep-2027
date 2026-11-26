class Solution {
    public boolean canAliceWin(int n) {
        int a=0,b=0;
        int tor=10;
        if(n<10){
            return false;
            
        }
        while(true){
            n-=tor;
            a++;
            tor--;
            if(tor>n){
                break;
            }
        }
        if(a%2!=0){
            return true;
        }



        return false;
    }
}