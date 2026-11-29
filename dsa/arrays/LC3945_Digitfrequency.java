//https://leetcode.com/problems/digit-frequency-score/
class Solution {
    public int digitFrequencyScore(int n) {
        int sum=0;
        while(n>0){
            sum+=n%10;
            n/=10;
        }
        return sum;
    }
}