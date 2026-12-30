class Solution {
    public String kthDistinct(String[] arr, int k) {
       List<String> dist=new ArrayList<>();
       Set<String> set=new HashSet<>();

       for(String s:arr){
        if(set.contains(s)){
            dist.remove(s);
        }else{
            dist.add(s);
        }
        set.add(s);
       } 

       return dist.size()<k ? "":dist.get(k-1);
    }
}