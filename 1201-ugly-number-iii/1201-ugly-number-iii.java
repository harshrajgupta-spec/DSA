class Solution {
    public long gcd(long a, long b){
        if(b==0){
            return a;
        }
        return gcd(b, a%b);
    }
    public long lcm(long a, long b){
        return a*b/gcd(a,b);
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
            long ab=lcm(a,b), bc=lcm(b,c), ac=lcm(a,c), abc=lcm(a, lcm(b,c));
            long x=1;
            long y=2000000000L;


            while(x<y){
                long mid=x+(y-x)/2;
                long n1=mid/a+mid/b+mid/c-mid/ab-mid/ac-mid/bc+mid/abc;

                if(n1<n){
                    x=mid+1;
                }
                else{
                    y=mid;
                }
            }
            return (int)x;
    }
}