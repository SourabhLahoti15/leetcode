class Solution {
    int[] parent;
    int[] size;
    public int find(int x) {
        if (x == parent[x]) return x;
        return parent[x] = find(parent[x]);
    }
    public void union(int u, int v) {
        int uparent = find(u);
        int vparent = find(v);
        if (uparent == vparent) return;
        if (size[uparent] > size[vparent]) {
            parent[vparent] = uparent;
            size[uparent] += size[vparent];
        } else {
            parent[uparent] = vparent;
            size[vparent] += size[uparent];
        }
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        size = new int[n];
        for (int i=0; i<n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
        boolean[] result = new boolean[requests.length];
        for (int i=0; i<requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];
            int uparent = find(u);
            int vparent = find(v);
            boolean canBeFriends = true;
            for (int[] restriction : restrictions) {
                int xparent = find(restriction[0]);
                int yparent = find(restriction[1]);
                if ((uparent == xparent && vparent == yparent) || (uparent == yparent && vparent == xparent)) {
                    canBeFriends = false;
                    break;
                }
            }
            if (canBeFriends) {
                union(u, v);
            }
            result[i] = canBeFriends;
        }
        return result;
    }
}