class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> q = new LinkedList<>();
        int rows = grid.length;
        int cols = grid[0].length;
        int count = 0;
        int fresh = 0;
        int[] dr = { -1, 1, 0, 0 };
        int[] dc = { 0, 0, -1, 1 };
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 1)
                    fresh++;
                else if (grid[i][j] == 2) {
                    q.add(new int[] { i, j });
                }
            }
        }
        // if (fresh == 0)
        //     return 0;
        while (!q.isEmpty()&&fresh>0) {
            int size = q.size();
            for (int i = 0; i < size; i++) {

                int[] cur = q.poll();
                int r = cur[0];
                int c = cur[1];

                for (int k = 0; k < 4; k++) {
                    int nr = r + dr[k];
                    int nc = c + dc[k];
                    if (nr >= 0 && nr < rows &&
                            nc >= 0 && nc < cols && grid[nr][nc] == 1) {
                        fresh--;
                        q.add(new int[] { nr, nc });
                        grid[nr][nc] = 2;
                    }

                }
            }
            count++;
        }
        return fresh == 0 ? count : -1;

    }
}