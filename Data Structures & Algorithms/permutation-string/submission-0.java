class Solution {
    public boolean checkInclusion(String s1, String s2) {
        
        int n= s1.length();
        int m= s2.length();
        HashMap<Character, Integer> mapp= new HashMap<>();

        for(int i= 0; i< n; i++){
        mapp.put(s1.charAt(i), mapp.getOrDefault(s1.charAt(i), 0) + 1);
        }
        int count= mapp.size();
        int i= 0;
        int j= 0;
        while(j < m){
             char k1= s2.charAt(j);
             if(mapp.containsKey(k1)){
                 mapp.put(k1, mapp.get(k1) - 1);

                if(mapp.get(k1) == 0)
                count--;
             }

              if(j-i+1 < n){
                j++;
              }
              else if(j-i+1 == n){

                if(count == 0)   return true;
                else{
                       char k2= s2.charAt(i);
                        if(mapp.containsKey(k2)){
                             mapp.put(k2, mapp.get(k2) + 1);

                            if(mapp.get(k2) == 1)
                             count++;
                        }
                       i++;
                       j++;
                }
              } 
        }

        return false;
    }
}
