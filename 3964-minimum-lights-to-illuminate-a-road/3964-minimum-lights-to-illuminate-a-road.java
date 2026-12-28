class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int[] dum=new int[n];
        int i=0;
        for(int light:lights){
            dum[i]=light;
            i++;
        }
        boolean [] visited =new boolean[lights.length];

        int[] diff=new int[n+1];
        for(i=0;i<lights.length;i++){
            if(dum[i]>0){
                int v = dum[i];
                int start=Math.max(0,i-v);
                int end=Math.min(n-1,i+v);
                diff[start]+=1;
                diff[end+1]-=1;
            }
        }
        int active=0;
        for( i=0;i<n;i++){
            active+=diff[i];
            if(active>0){
                visited[i]=true;
            }
        }
        int ans=0;
        i=0;
        while(i<n){
            if(visited[i]){
                i++;
            }else{
                ans++;
                i+=3;
            }
        }
        return ans;
    }
}