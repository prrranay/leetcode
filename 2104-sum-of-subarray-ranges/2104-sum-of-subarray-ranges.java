class Solution {
    public long subArrayRanges(int[] nums) {
        long ans=0l;
        for(int i=0;i<nums.length;i++){
            int min=nums[i];
            int max=nums[i];
            for(int j=i+1;j<nums.length;j++){
                max=Math.max(max,nums[j]);
                min=Math.min(min,nums[j]);
                ans+=1l*(max-min);
            }
        }
        return ans;
    }
}