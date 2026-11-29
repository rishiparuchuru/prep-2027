//https://leetcode.com/problems/gcd-of-odd-and-even-sums/?envType=problem-list-v2&envId=math
public class LC3658_GCDofODDn {
    public int gcdOfOddEvenSums(int n) {
        int a=n*n;
        int b=a+n;
        return gcd(a,b);
    }
    private int gcd(int a,int b){
        if(b==0){
            return a;
        }
        return gcd(b,a%b);

}
}
/*class Solution {
    return n;
}*/
