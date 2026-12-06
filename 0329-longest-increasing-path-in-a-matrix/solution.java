class Solution {
    public int longestIncreasingPath(int[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;
        int c=1;
        int[][] mem = new int[n][m];
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                mem[i][j]=-1;
            }
        }
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            c=Math.max(c,fun(i,j,n,m,matrix,mem));
        }
        return c;

    }

    int fun(int i,int j,int n,int m,int[][] aa,int[][] mem)
    {
        
        int nr[] = {-1, 1, 0, 0};
        int nc[] = {0, 0, -1, 1};
        int a=1;

        if(i>=n || i<0 || j>=m || j<0)
        return 0;

        if(mem[i][j]!=-1)
        return mem[i][j];

        for(int k=0;k<4;k++)
        {
           int r=i+nr[k];
           int c=j+nc[k];
            if(r<n && r>=0 && c>=0 && c<m)
            {
            if(aa[i][j]<aa[r][c])
            a = Math.max(a, 1 + fun(r,c,n,m,aa,mem));
            }
        }
        mem[i][j]=a;
        return a;
    }
}