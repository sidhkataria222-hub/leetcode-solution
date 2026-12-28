
import java.util.*;

class Solution {
    public int divisibleGame(int[] nums) {

        int MOD = 1_000_000_007;

        Set<Integer> factors = new HashSet<>();

    
        for (int num : nums) {

            int x = num;

            for (int p = 2; p <= x / p; p++) {

                if (x % p == 0) {

                    factors.add(p);

                    while (x % p == 0) {
                        x /= p;
                    }
                }
            }

            if (x > 1) {
                factors.add(x);
            }
        }

        
        if (factors.isEmpty()) {
            return MOD - 2;
        }

        long maxDiff = Long.MIN_VALUE;
        int bestK = Integer.MAX_VALUE;

    
        for (int k : factors) {

            long curr = 0;
            long best = Long.MIN_VALUE;

            
            for (int num : nums) {

                long val = (num % k == 0)
                           ? num : -num;

                curr = Math.max(val, curr + val);

                best = Math.max(best, curr);
            }


            if (best > maxDiff ||
                (best == maxDiff && k < bestK)) {

                maxDiff = best;
                bestK = k;
            }
        }

        long ans = (maxDiff * bestK) % MOD;

        return (int)((ans + MOD) % MOD);
    }
}
