class Solution {
    public int[][] updateMatrix(int[][] mat) {
        Queue<int[]> q = new LinkedList<>();
        int rows=mat.length;
        int cols=mat[0].length;
        for(int i=0;i<rows;i++)
        {
            for(int j=0;j<cols;j++)
            {
                if(mat[i][j]==0)
                {
                    q.add(new int[] {i,j});
                }
            }
        }
        for (int i = 0; i < rows; i++)
    for (int j = 0; j < cols; j++) {
        if (mat[i][j] == 0) q.add(new int[]{i, j});
        else mat[i][j] = -1;              // unvisited
    }

        int dr[]={-1,1,0,0};
        int dc[]={0,0,-1,1};
        
        int count=0;
        while(!q.isEmpty())
        {
            int size=q.size();
            count++;
        for(int i=0;i<size;i++)
        {
            int[] cur=q.poll();
            int r=cur[0];
            int c=cur[1];
            
            for(int k=0;k<4;k++)
            {
                int nr=r+dr[k];
                int nc=c+dc[k];
                if(nr>=0 && nr<rows && nc>=0 && nc<cols && mat[nr][nc]==-1)
                {
                    mat[nr][nc]=count;
                    q.add(new int[]{nr,nc});
                }
            }
        }
        }
        return mat;
    }
}