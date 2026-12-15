class Solution {
    int[][] dirs = {{-1, 0}, {0, -1}, {0, 1}, {1, 0}};
    int m;
    int n;
    int row2, col2;
    public void dfs(int[][] land, boolean[][] visited, int x, int y) {
        if (x < 0 || x >= m || y < 0 || y >= n) return;
        if (land[x][y] == 0) return;
        if (visited[x][y]) return;
        visited[x][y] = true;
        row2 = Math.max(row2, x);
        col2 = Math.max(col2, y);
        for (int[] dir : dirs) {
            int newx = x + dir[0];
            int newy = y + dir[1];
            dfs(land, visited, newx, newy);
        }
    }
    public int[][] findFarmland(int[][] land) {
        m = land.length;
        n = land[0].length;
        boolean[][] visited = new boolean[m][n];
        List<int[]> ans = new ArrayList<>();
        for (int row1 = 0; row1 < m; row1++) {
            for (int col1 = 0; col1 < n; col1++) {
                if (land[row1][col1] == 1 && !visited[row1][col1]) {
                    row2 = 0;
                    col2 = 0;
                    dfs(land, visited, row1, col1);
                    int[] arr = new int[]{row1, col1, row2, col2};
                    ans.add(arr);
                }
            }
        }
        return ans.stream().toArray(int[][] :: new);
    }
}