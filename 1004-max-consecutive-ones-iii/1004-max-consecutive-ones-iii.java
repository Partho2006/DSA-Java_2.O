class Solution {
    public int longestOnes(int[] nums, int k) {
        int low=0, high=0, zero=0;
        int maxi=0;

        while (high < nums.length){
            if (nums[high] == 0){
                zero++;
            }
            while (zero > k){
                if (nums[low] == 0){
                    zero--;
                }
                low++;
            }

            maxi=Math.max(maxi, high-low+1);
            high++;
        }
        return maxi;
    }
}