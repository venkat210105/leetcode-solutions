class Solution {
    public int numIslands(char[][] grid) {
        int[] dr = { -1, 1, 0, 0 };
        int[] dc = { 0, 0, -1, 1 };
        int count = 0;
        int rows = grid.length;
        int cols = grid[0].length;
        Queue<int[]> q = new LinkedList<>();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (grid[i][j] == '1') {
                    count++;

                    // Starting cell
                    q.add(new int[] { i, j });
                    grid[i][j] = '0';
                    while (!q.isEmpty()) {
                        int[] cur = q.poll();
                        int r = cur[0];
                        int c = cur[1];
                        for (int k = 0; k < 4; k++) {
                            int nr = r + dr[k];
                            int nc = c + dc[k];

                            if (nr >= 0 && nr < rows &&
                                    nc >= 0 && nc < cols) {
                                if (grid[nr][nc] == '1') {
                                    grid[nr][nc] = '0';
                                    q.add(new int[] { nr, nc });
                                }
                            }
                        }
                    }
                }
            }

        }
        return count;
    }
}