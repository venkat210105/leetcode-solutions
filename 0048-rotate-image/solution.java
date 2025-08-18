class Solution {
    public void rotate(int[][] m) {

        for (int i = 0; i < m.length; i++) {
    for (int j = i + 1; j < m[i].length; j++)
            {
                swap(m,i,j);
            }
    }
     for (int i = 0; i < m.length; i++) {
    for (int j = 0; j < m[i].length/2; j++) {
        int t=m[i][j];
        m[i][j]=m[i][m.length-j-1];
        m[i][m.length-j-1]=t;
    }
}
    
}
void swap(int [][]m,int i,int j)
    {
        int t=m[i][j];
        m[i][j]=m[j][i];
        m[j][i]=t;
    }
}