class Solution{
    int[] parent;
    int find(int x){
        if(parent[x]==x) return x;
        return parent[x]=find(parent[x]);
    }
    void unionFind(int x,int y){
        int root1=find(x),root2=find(y);
        if(root1!=root2) parent[root2]=root1;
    }
    public int[] findRedundantConnection(int[][] edges){
        parent=new int[edges.length+1];
        for(int i=0;i<=edges.length;i++) parent[i]=i;
        for(int[] edge:edges){
            int u=edge[0],v=edge[1];
            if(find(u)==find(v)) return edge;
            unionFind(u,v);
        }
        return new int[]{};
    }
}