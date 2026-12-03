class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        
        int n= nums.length;
        int m= n-k+1;
        int ans[]= new int[m];
        int x= 0;

        int i= 0;
        int j= 0;
        ArrayList<Integer> temp= new ArrayList<>();

        while(j < n){
            
            while(temp.size() != 0 && nums[j] > temp.get(temp.size()-1)){
                temp.remove(temp.size()-1);
            }
            temp.add(nums[j]);

            if(j-i+1 < k){
                j++;
            }
            else if(j-i+1 == k){
                
                ans[x] = temp.get(0);
                x++;
                if(nums[i]== temp.get(0))
                temp.remove(0);
                i++; j++;
            }
        }
        return ans;
    }
}
