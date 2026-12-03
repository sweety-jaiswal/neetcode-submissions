class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        
        int n= nums.length;
        int i= 0;
        int j= 0;
        int sum= 0;
        int ans= Integer.MAX_VALUE;

        while(j < n){

            sum += nums[j];

            if(sum < target){
                j++;
            }
            else if(sum >= target){

                while(sum >= target){
                    ans= Math.min(ans, j-i+1);
                    sum -= nums[i];
                    i++;
                }
                j++;
            }

        }

        return ans == Integer.MAX_VALUE ? 0 : ans;

    }
}