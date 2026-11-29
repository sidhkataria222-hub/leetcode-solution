//restrictions[i] = [u, v]: Person u aur v kabhi friends nahi ban sakte, directly ya indirectly.
//requests[i] = [u, v]: Person u aur v friends banna chahte hain.
//pu = find(u)
//pv = find(v)
//Agar pu == pv, already friends hain, accept.
//Otherwise restrictions traverse karo.
//Agar kisi restriction [a,b] ke liye:
// find(a) == pu and find(b) == pv, OR
// find(a) == pv and find(b) == pu
//Toh request reject.
//Otherwise union(pu,pv) and accept.

class Solution {

    int[] parent;
    int[] rank;

    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public void union(int x, int y) {
        int px = find(x);
        int py = find(y);

        if (px == py) return;

        if (rank[px] < rank[py]) {
            parent[px] = py;
        } 
        else if (rank[px] > rank[py]) {
            parent[py] = px;
        } 
        else {
            parent[py] = px;
            rank[px]++;
        }
    }

    public boolean[] friendRequests(
        int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            if (pu == pv) {
                ans[i] = true;
                continue;
            }

            boolean valid = true;

            for (int[] r : restrictions) {

                int a = find(r[0]);
                int b = find(r[1]);

                if ((a == pu && b == pv) ||
                    (a == pv && b == pu)) {

                    valid = false;
                    break;
                }
            }

            if (valid) {
                union(pu, pv);
                ans[i] = true;
            } 
            else {
                ans[i] = false;
            }
        }

        return ans;
    }
}
