
class Solution {

    int[] parent = new int[26];

    public int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    public void union(int a, int b) {

        int pa = find(a);
        int pb = find(b);

        if (pa != pb) {
            parent[pa] = pb;
        }
    }

    public boolean equationsPossible(String[] equations) {
        for (int i = 0; i < 26; i++) {
            parent[i] = i;
        }
        for (String s : equations) {

            if (s.charAt(1) == '=') {

                int a = s.charAt(0) - 'a';
                int b = s.charAt(3) - 'a';

                union(a, b);
            }
        }
        for (String s : equations) {

            if (s.charAt(1) == '!') {

                int a = s.charAt(0) - 'a';
                int b = s.charAt(3) - 'a';

                if (find(a) == find(b)) {
                    return false;
                }
            }
        }

        return true;
    }
}
