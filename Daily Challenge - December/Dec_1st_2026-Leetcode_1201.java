// -- Leetcode 1201 -- 
// -- Ugly Number III -- 

APPROACH 
  // Using Binary Search + Inclusion-Exclusion Principle
  
class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long lab=lcm(a,b);
        long lac=lcm(a,c);
        long lbc=lcm(b,c);
        long labc=lcm(lab,c);

        long lo=1, 
            hi=2_00_00_00_00_0L;
            while(lo<hi){
                long mid=lo+(hi-lo)/2;
                if(count(mid,a,b,c,lab,lac,lbc,labc)>=n){
                    hi=mid;
                }else{
                    lo=mid+1;
                }

            }
            return (int)lo;
    
    }

    // Inclusion-Exclusion: count the ugly number in [1,x].
    private long count(long x, long a, long b, long c, long lab, long lac, long lbc, long labc){
        return x/a+x/b+x/c-x/lab-x/lac-x/lbc+x/labc;
    }
    private long gcd(long a, long b){
        while(b != 0){
            long temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
    private long lcm(long a, long b){
        return (a/gcd(a,b))*b;
    }
}

/*
Complexity:
    Time complexity:
        O(log V + log C)
          Where V=2×10^9 be the upper bound of the binary search, and let C=max(a,b,c), where a, b, and c are the given divisors.
    Space complexity:
        O(1)
*/
