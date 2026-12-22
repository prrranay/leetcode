class Solution {
    public int minDeletion(String s, int k) {
        int[] freq=new int[26];
        int dist=0;
        for(char c:s.toCharArray()){
            if(freq[c-'a'] == 0){
                dist++;
            }
            freq[c-'a']++;
        }

        if(dist<=k) return 0;
        
        Arrays.sort(freq);
        int ans=0;
        for(int num:freq){
            if(num==0){
                continue;
            }
            ans+=num;
            dist--;
            if(dist==k){
                break;
            }
        }
        return ans;
    }
}