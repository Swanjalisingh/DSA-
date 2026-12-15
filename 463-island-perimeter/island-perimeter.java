class Solution {
    int perimeter = 0;
    public int islandPerimeter(int[][] grid) {
       
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visited = new boolean[m][n];
        for(int i =0; i<m; i++){
            for(int j =0; j<n; j++){
                if(grid[i][j]==1){
                    dfs(grid , visited, i, j);
                    return perimeter;

                }
                
            }
        }
        return 0;
        
    }
     public void dfs(int[][] grid , boolean[][] visited , int i ,int  j){
        //boundary condition;
        int m = grid.length;
        int n = grid[0].length;
        if(i<0||j<0||i>=m||j>=n){
            perimeter++;
            return;
        }
        if(grid[i][j]==0){
            perimeter++;
            return;
        }
        if(visited[i][j]){
            return ;
        }
        visited[i][j] = true;
        dfs(grid , visited , i-1 , j);
        dfs(grid , visited , i+1, j);
        dfs(grid , visited , i, j-1);
        dfs(grid , visited , i , j+1);

     }
}