class Solution{
    public int maxFrequencyElements(int[] nums){
        HashMap<Integer,Integer> mp=new HashMap<>();
        for(int num:nums) mp.put(num,mp.getOrDefault(num,0)+1);
        int max=0,count=0;
        for(int num:nums) max=Math.max(max,mp.get(num));
        for(int num:nums) if(mp.get(num)==max) count++;
        return count;
    }
}