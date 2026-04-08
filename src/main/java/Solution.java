class Solution {
    public int xorAfterQueries(int[] nums, int[][] queries) {
        for (int[] q : queries) {
            for (int i = q[0]; i <= q[1]; i += q[2]) {
                nums[i] = (int) ((1L * nums[i] * q[3]) % 1_000_000_007);
            }
        }
        int res = nums[0];
        for (int i = 1; i < nums.length; i++) {
            res ^= nums[i];
        }
        return res;
    }
}