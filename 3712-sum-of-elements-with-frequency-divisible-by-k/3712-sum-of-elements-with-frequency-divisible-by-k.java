class Solution{
    public int sumDivisibleByK(int[] nums, int k){
        HashMap<Integer,Integer> mp=new HashMap<>();
        int sum=0;
        for(int num:nums) mp.put(num,mp.getOrDefault(num,0)+1);
        for(int num:nums) if(mp.get(num)%k==0) sum+=num;
        return sum;
    }
}