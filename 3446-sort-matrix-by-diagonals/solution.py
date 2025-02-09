class Solution:
    def sortMatrix(self, g: list[list[int]]) -> list[list[int]]:
        n = len(g)
        for d in range(n):
            d_vals = []
            i, j = d, 0
            while i < n and j < n:
                d_vals.append(g[i][j])
                i += 1
                j += 1
            d_vals.sort(reverse=True)
            i, j = d, 0
            idx = 0
            while i < n and j < n:
                g[i][j] = d_vals[idx]
                i += 1
                j += 1
                idx += 1

        for d in range(1, n):
            d_vals = []
            i, j = 0, d
            while i < n and j < n:
                d_vals.append(g[i][j])
                i += 1
                j += 1
            d_vals.sort()
            i, j = 0, d
            idx = 0
            while i < n and j < n:
                g[i][j] = d_vals[idx]
                i += 1
                j += 1
                idx += 1

        return g
