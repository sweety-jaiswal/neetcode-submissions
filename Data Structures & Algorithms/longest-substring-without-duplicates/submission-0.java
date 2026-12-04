class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        HashSet<Character> sett= new HashSet<>();
        int n= s.length();
        int i= 0;
        int j= 0;
        int ans= 0;

        while(j < n){

            if(sett.contains(s.charAt(j))){
                while(sett.contains(s.charAt(j))){
                    sett.remove(s.charAt(i));
                    i++;
                }
                continue;
            }
            sett.add(s.charAt(j));

            ans= Math.max(ans, j-i+1);
            j++;
             
        }

        return ans;
    }
}
