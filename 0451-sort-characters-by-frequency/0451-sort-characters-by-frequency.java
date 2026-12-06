class Solution{
    public String frequencySort(String s){
        HashMap<Character,Integer> mp=new HashMap<>();
        for(char c:s.toCharArray()) mp.put(c,mp.getOrDefault(c,0)+1);
        PriorityQueue<Character> pq=new PriorityQueue<>((a,b)->mp.get(b)-mp.get(a));
        for(char c:mp.keySet()) pq.add(c);
        StringBuilder sb=new StringBuilder();
        while(!pq.isEmpty()){
            char c=pq.poll();
            for(int i=0;i<mp.get(c);i++) sb.append(c);
        }
        return sb.toString();
    }
}