class Solution {
    public int pivotIndex(int[] nums) {
        int total = 0;
        int prefix = 0;

        for (int i = 0; i < nums.length; i++) {
            total = total + nums[i];
        }

        for (int i = 0; i < nums.length; i++) {
            int right = total - prefix - nums[i];

            if (prefix == right) {
                return i;
            }

            prefix = prefix + nums[i];
        }

        return -1;
    }
}