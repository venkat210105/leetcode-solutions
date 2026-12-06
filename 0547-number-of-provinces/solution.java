class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean[] v = new boolean[n];
        Queue<Integer> q = new LinkedList<>();
        int c = 0;
        for (int i = 0; i < n; i++) {
            if (!v[i]) {
                v[i] = true;
                c++;
                q.add(i);
            }

            while (!q.isEmpty()) {
                int node = q.poll();
                for (int j = 0; j < n; j++) {

                    if (isConnected[node][j] == 1 && !v[j]) {
                        v[j] = true;
                        q.add(j);

                    }
                }
            }
        }
        return c;
    }
}