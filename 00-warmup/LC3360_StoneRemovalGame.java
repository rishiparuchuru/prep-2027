class Solution {
    public boolean canAliceWin(int n) {
        int a=0;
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
        return a%2!=0;
    }
}