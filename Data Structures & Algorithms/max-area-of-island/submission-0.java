class Solution {
    int area;
    public int maxAreaOfIsland(int[][] grid) {
        if (grid == null || grid.length == 0){
            return 0;
        }
        int maxArea = 0;
        for (int i = 0; i < grid.length ; i++) {
            for (int j = 0; j < grid[i].length; j ++) {
                area = 0;
                maxArea = Math.max(dfs(grid, i, j), maxArea);
            }
        }

        return maxArea;
    }

    public int dfs(int[][] grid, int i, int j){
        if (i<0 || i>=grid.length || j<0 || j>=grid[i].length || grid[i][j] == 0) {
            return area;
        }

        grid[i][j] = 0;
        area+=1;
        dfs (grid, i+1, j);
        dfs (grid, i-1, j);
        dfs (grid, i, j+1);
        dfs (grid, i, j-1);
        return area;
    }
}
