class Solution {
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int count = 0;

        for (int i=0;i<n;i++){
            for (int j=0;j<m;j++){
                if (grid[i][j]=='1'){
                    count++;
                    check(grid,i,j);
                }
            }
        }
        return count;
        
    }

    public void check(char[][] grid, int i, int j){

        int n = grid.length;
        int m = grid[0].length;

        if (i<0 || j<0 || i>=n || j>=m || grid[i][j] =='0'){
            return;
        }

        grid[i][j] = '0';

        check(grid,i-1,j);
        check(grid,i+1,j);
        check(grid,i,j-1);
        check(grid,i,j+1);


    }


}



