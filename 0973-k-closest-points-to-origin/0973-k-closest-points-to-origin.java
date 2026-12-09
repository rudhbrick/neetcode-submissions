class Solution{
    public int[][] kClosest(int[][] points,int k){
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->Integer.compare(b[0],a[0]));
        int[][] ans=new int[k][2];
        for(int i=0;i<points.length;i++){
            int x=points[i][0],y=points[i][1];
            int distance=(x*x)+(y*y);
            pq.offer(new int[]{distance,x,y});
            if(pq.size()>k) pq.poll();
        }
        for(int i=0;i<k;i++){
            int[] curr=pq.poll();
            ans[i]=new int[]{curr[1],curr[2]};
        }
        return ans;
    }
}