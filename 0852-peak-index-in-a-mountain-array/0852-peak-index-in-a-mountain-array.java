class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int low = 0;
        int high = arr.length - 1;
        int f = -1;
        while(low < high){
            int a = (low + high)/2;
            if(arr[a] < arr[a + 1]){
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