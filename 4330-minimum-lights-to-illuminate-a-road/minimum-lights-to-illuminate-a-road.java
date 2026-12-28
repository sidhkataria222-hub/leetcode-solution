
class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;
        int[] diff = new int[n + 1];

        
        for (int i = 0; i < n; i++) {

            int v = lights[i];

            if (v > 0) {

                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);

                diff[l]++;
                diff[r + 1]--;
            }
        }

    
        int active = 0;
        int count = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {

            active += diff[i];

            if (active == 0) {
                count++;
            } 
            else {
                ans += (count + 2) / 3;
                count = 0;
            }
        }

        
        ans += (count + 2) / 3;

        return ans;
    }
}
