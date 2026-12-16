class Solution {
    public int search(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;

        while(low <= high){
            int ans = (low + high)/2;

            if(nums[ans] == target){
                return ans;
            }

            if(nums[ans] < target){
                low = ans + 1;
            }else{
                high = ans - 1;
            }
        }
        return -1;
    }
}