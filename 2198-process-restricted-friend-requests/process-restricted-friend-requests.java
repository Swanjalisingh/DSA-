
class Solution {
    int[] parent;

    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            boolean canMerge = true;

            // Check all restrictions
            for (int[] r : restrictions) {

                int a = find(r[0]);
                int b = find(r[1]);

                // Merging u and v would violate restriction
                if ((a == pu && b == pv) ||
                    (a == pv && b == pu)) {

                    canMerge = false;
                    break;
                }
            }

            if (canMerge) {
                parent[pu] = pv;
                ans[i] = true;
            } else {
                ans[i] = false;
            }
        }

        return ans;
    }
}
