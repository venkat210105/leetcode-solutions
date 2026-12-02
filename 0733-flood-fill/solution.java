class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int rows = image.length;
        int cols = image[0].length;
        boolean[][] v = new boolean[rows][cols];
        int[] dr = { -1, 1, 0, 0 };
        int[] dc = { 0, 0, -1, 1 };
        int og = image[sr][sc];
        if(og==color)
        return image;
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[] { sr, sc });
        v[sr][sc] = true;
        image[sr][sc] = color;

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int r = cur[0];
            int c = cur[1];
            for (int k = 0; k < 4; k++) {
                int nr = r + dr[k];
                int nc = c + dc[k];
                if (nr >= 0 && nr < rows &&
                        nc >= 0 && nc < cols) {
                    if (!v[nr][nc] && image[nr][nc] == og) {
                        q.add(new int[] { nr, nc });
                        v[nr][nc] = true;
                        image[nr][nc] = color;
                    }

                }
            }
        }
        return image;
    }
}