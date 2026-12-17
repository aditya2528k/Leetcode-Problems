class Solution {
    public int findPeakElement(int[] nums) {
        if(nums.length ==  1){
            return 0;
        }
        int low = 0;
        int high = nums.length - 1;
        int f = -1;
        while(low < high){
            int a  = (low + high)/2;
            if(nums[a] < nums[a + 1]){
                low = a + 1; 
            }else{
                f = a;
                high = a;
            }
        }
        f = low;
        return f;
    }
}