class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int count = 0;
        boolean[][]visited = new boolean[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(!visited[i][j] && grid[i][j]=='1'){
                    bfs(i,j,visited,grid);
                    count++;
                }
            }
        }
        return count;
    }
    private void bfs(int i,int j,boolean[][]visited,char[][]grid){
        int m = grid.length;
        int n = grid[0].length;
        Queue<Pair>q = new LinkedList<>();
        q.add(new Pair(i,j));
        while(q.size()>0){
            Pair front = q.remove();
            int row = front.row;
            int col = front.col;
            if(!visited[row][col] && grid[row][col]=='1'){
                visited[row][col] = true;

                if(row>0) q.add(new Pair(row-1,col));
                if(row<m-1) q.add(new Pair(row+1,col));
                if(col>0) q.add(new Pair(row,col-1));
                if(col<n-1) q.add(new Pair(row,col+1));
            }
        }
    }
}

class Pair{
    int row;
    int col;
    Pair(int row,int col){
        this.row = row;
        this.col = col;
    }
}