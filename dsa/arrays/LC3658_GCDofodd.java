public class LC3658_GCDofodd {
    public int gcdOfOddEvenSums(int n) {
        int a=0,b=0;
        for(int i=0;i<2*n;i++){
            if(i%2==0){
                b+=i;
            }else{
                a+=i;
            }
        }
        return gcd(a,b);
    }
    private int gcd(int a,int b){
        if(b==0){
            return a;
        }
        return gcd(b,a%b);
    }
}
