class Solution{
    void dfs(int[][] image,int sr,int sc,int og,int color){
        if(sr<0||sr>=image.length||sc<0||sc>=image[0].length||image[sr][sc]!=og||og==color) return;
        image[sr][sc]=color;
        dfs(image,sr+1,sc,og,color);
        dfs(image,sr-1,sc,og,color);
        dfs(image,sr,sc+1,og,color);
        dfs(image,sr,sc-1,og,color);
    }
    public int[][] floodFill(int[][] image,int sr,int sc,int color){
        int og=image[sr][sc];
        dfs(image,sr,sc,og,color);
        return image;
    }
}