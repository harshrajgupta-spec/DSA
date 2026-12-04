class Solution {
    public int oddCells(int m, int n, int[][] indices) {
        int x = indices.length;
        int[] a = new int[m];
        int[] b = new int[n];
        for (int i = 0; i < x; i++) {
            a[indices[i][0]]++;
            b[indices[i][1]]++;
        }
        int e = 0, f = 0;
        for (int i = 0; i < m; i++) {
            if (a[i] % 2 == 1) e++;
        }
        for (int i = 0; i < n; i++) {
            if (b[i] % 2 == 1) f++;
        }
        return Math.abs(e * n + f * m - e * f * 2);
    }
}