class Solution {
    public int findMin(int[] nums) {
        int low = 0;
        int high = nums.length - 1;
        int a = -1;
        if(nums[0] <= nums[high]){
            return nums[0];
        }
        while(low <= high){
            int mid = (low + high)/2;
            if(nums[mid] >= nums[0]){
                low = mid + 1;
            }else{
                a = mid;
                high = mid - 1;
            }
        }
        return nums[a];
    }
}