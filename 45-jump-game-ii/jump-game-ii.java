class Solution {
    public int jump(int[] nums) {
        int jumps = 0;
        int current = 0;
        int fur = 0;

        for (int i = 0; i < nums.length - 1; i++) {
            fur = Math.max(fur, i + nums[i]);

            if (i == current) {
                jumps++;
                current = fur;
            }
        }
        return jumps;
    }
}