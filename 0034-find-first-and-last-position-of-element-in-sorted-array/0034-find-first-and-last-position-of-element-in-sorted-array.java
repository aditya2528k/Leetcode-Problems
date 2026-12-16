class Solution {
    public int[] searchRange(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;
        int f = -1;

        while (low <= high) {
            int a = low + (high - low) / 2;

            if (nums[a] < target) {
                low = a + 1;
            } 
            else if (nums[a] > target) {
                high = a - 1;
            } 
            else {
                f = a;
                high = a - 1;
            }
        }

        low = 0;
        high = nums.length - 1;
        int l = -1;

        while (low <= high) {
            int a = low + (high - low) / 2;

            if (nums[a] < target) {
                low = a + 1;
            } 
            else if (nums[a] > target) {
                high = a - 1;
            } 
            else {
                l = a;
                low = a + 1;
            }
        }

        return new int[]{f, l};
    }
}