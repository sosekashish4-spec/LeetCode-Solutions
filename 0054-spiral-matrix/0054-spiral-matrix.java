class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        ArrayList<Integer> arr = new ArrayList<>();
        int count = 0;
        int target = matrix.length * matrix[0].length;
        int fr = 0, fc = 0;
        int lr = matrix.length - 1;
        int lc = matrix[0].length - 1;
        while (fr <= lr && fc <= lc && count != target) {
            for (int i = fc; i <= lc; i++) {
                arr.add(matrix[fr][i]);
                count++;
            }
            fr++;

            if (count == target) return arr;
            for (int i = fr; i <= lr; i++) {
                arr.add(matrix[i][lc]);
                count++;
            }
            lc--;

            if (count == target) return arr;
            for (int i = lc; i >= fc; i--) {
                arr.add(matrix[lr][i]);
                count++;
            }
            lr--;

            if (count == target) return arr;
            for (int i = lr; i >= fr; i--) {
                arr.add(matrix[i][fc]);
                count++;
            }
            fc++;
        }
        return arr;
    }
}