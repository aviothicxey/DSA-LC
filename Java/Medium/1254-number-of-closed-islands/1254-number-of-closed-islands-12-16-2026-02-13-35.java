class Solution {
    public int closedIsland(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int cnt = 0;
        boolean[][] vis = new boolean[m][n];
        
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (!vis[i][j] && grid[i][j] == 0) {
                    boolean closed = bfs(vis, grid, m, n, i, j);
                    if (closed) cnt++;
                }
            }
        }
        return cnt;
    }
    
    boolean bfs(boolean[][] vis, int[][] grid, int m, int n, int row, int col) {
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{row, col});
        vis[row][col] = true;
        
        int[] drow = {-1, 0, 1, 0};
        int[] dcol = {0, 1, 0, -1};
        boolean touchesBorder = false;
        
        while (!q.isEmpty()) {
            int[] cell = q.poll();
            int r = cell[0], c = cell[1];
            
            // Check if this cell is on the border
            if (r == 0 || r == m - 1 || c == 0 || c == n - 1) {
                touchesBorder = true;
            }
            
            for (int i = 0; i < 4; i++) {
                int nrow = r + drow[i];
                int ncol = c + dcol[i];
                if (nrow >= 0 && ncol >= 0 && nrow < m && ncol < n 
                    && !vis[nrow][ncol] && grid[nrow][ncol] == 0) {
                    vis[nrow][ncol] = true;
                    q.offer(new int[]{nrow, ncol});
                }
            }
        }
        return !touchesBorder;
    }
}