class Solution{
    public List<Integer> findDuplicates(int[] nums){
        HashMap<Integer,Integer> mp=new HashMap<>();
        HashSet<Integer> st=new HashSet<>();
        List<Integer> ans=new ArrayList<>();
        for(int num:nums) mp.put(num,mp.getOrDefault(num,0)+1);
        for(int num:nums) if(mp.get(num)>1&&st.add(num)) ans.add(num);
        return ans;
    }
}