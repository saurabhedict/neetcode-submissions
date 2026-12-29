// class Solution {
//     public class Pair{
//         int i;
//         int j;
//         int mov;
//         Pair(int i, int j, int mov){
//             this.i = i;
//             this.j = j;
//             this.mov = mov;
//         }
//     }
//     public void BFS(int i, int j, boolean[][] visited, int m, int n, int[][] grid){
//         Pair p = new Pair(i, j, 0);
//         Queue<Pair> q = new LinkedList<>();
//         q.add(p);
//         visited[i][j] = true;
//         while(!q.isEmpty()){
//             Pair front = q.remove();
//             int row = front.i;
//             int col = front.j;
//             int mov = front.mov;
//             if(grid[row][col] == 0) grid[i][j] = Math.min(grid[i][j], mov);
//             if(row>0 && !visited[row-1][col] && grid[row-1][col] != -1){
//                 q.add(new Pair(row-1, col, mov+1));
//                 visited[row-1][col] = true;
//             }
//             if(row<m && !visited[row+1][col] && grid[row+1][col] != -1){
//                 q.add(new Pair(row+1, col, mov+1));
//                 visited[row+1][col] = true;
//             }
//             if(col>0 && !visited[row][col-1] && grid[row][col-1] != -1){
//                 q.add(new Pair(row, col-1, mov+1));
//                 visited[row][col-1] = true;
//             }
//             if(col<n && !visited[row][col+1] && grid[row][col+1] != -1){
//                 q.add(new Pair(row, col+1, mov+1));
//                 visited[row][col+1] = true;
//             }

//         }
//     }
//     public void islandsAndTreasure(int[][] grid) {
//         int m = grid.length;
//         int n = grid[0].length;
//         for(int i = 0; i<m; i++){
//             for(int j = 0; j<n; j++){
//                 if(grid[i][j] == -1 || grid[i][j] == 0) continue;
//                 boolean[][] visited = new boolean[m][n];
//                 BFS(i, j, visited, m-1, n-1, grid);
//             }
//         }
//     }
// }









// class Solution {
//     public class Pair{
//         int i;
//         int j;
//         int mov;
//         Pair(int i, int j, int mov){
//             this.i = i;
//             this.j = j;
//             this.mov = mov;
//         }
//     }
//     public void BFS(int i, int j, boolean[][] visited, int m, int n, int[][] grid){
//         Pair p = new Pair(i, j, 0);
//         Queue<Pair> q = new LinkedList<>();
//         q.add(p);
//         visited[i][j] = true;
//         while(!q.isEmpty()){
//             Pair front = q.remove();
//             int row = front.i;
//             int col = front.j;
//             int mov = front.mov;
//             grid[row][col] = Math.min(grid[row][col], mov);
//             if(row>0 && !visited[row-1][col] && grid[row-1][col] != -1){
//                 q.add(new Pair(row-1, col, mov+1));
//                 visited[row-1][col] = true;
//             }
//             if(row<m && !visited[row+1][col] && grid[row+1][col] != -1){
//                 q.add(new Pair(row+1, col, mov+1));
//                 visited[row+1][col] = true;
//             }
//             if(col>0 && !visited[row][col-1] && grid[row][col-1] != -1){
//                 q.add(new Pair(row, col-1, mov+1));
//                 visited[row][col-1] = true;
//             }
//             if(col<n && !visited[row][col+1] && grid[row][col+1] != -1){
//                 q.add(new Pair(row, col+1, mov+1));
//                 visited[row][col+1] = true;
//             }

//         }
//     }
//     public void islandsAndTreasure(int[][] grid) {
//         int m = grid.length;
//         int n = grid[0].length;
//         for(int i = 0; i<m; i++){
//             for(int j = 0; j<n; j++){
//                 if(grid[i][j] != 0) continue;
//                 boolean[][] visited = new boolean[m][n];
//                 BFS(i, j, visited, m-1, n-1, grid);
//             }
//         }
//     }
// }









class Solution {
    public class Pair{
        int i;
        int j;
        int mov;
        Pair(int i, int j, int mov){
            this.i = i;
            this.j = j;
            this.mov = mov;
        }
    }
    public void BFS(boolean[][] visited, int m, int n, int[][] grid, Queue<Pair> q){
        while(!q.isEmpty()){
            Pair front = q.remove();
            int row = front.i;
            int col = front.j;
            int mov = front.mov;
            grid[row][col] = Math.min(grid[row][col], mov);
            if(row>0 && !visited[row-1][col] && grid[row-1][col] != -1){
                q.add(new Pair(row-1, col, mov+1));
                visited[row-1][col] = true;
            }
            if(row<m && !visited[row+1][col] && grid[row+1][col] != -1){
                q.add(new Pair(row+1, col, mov+1));
                visited[row+1][col] = true;
            }
            if(col>0 && !visited[row][col-1] && grid[row][col-1] != -1){
                q.add(new Pair(row, col-1, mov+1));
                visited[row][col-1] = true;
            }
            if(col<n && !visited[row][col+1] && grid[row][col+1] != -1){
                q.add(new Pair(row, col+1, mov+1));
                visited[row][col+1] = true;
            }

        }
    }
    public void islandsAndTreasure(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        Queue<Pair> q = new LinkedList<>();
        boolean[][] visited = new boolean[m][n];
        for(int i = 0; i<m; i++){
            for(int j = 0; j<n; j++){
                if(grid[i][j] != 0) continue;
                q.add(new Pair(i, j, 0));
                visited[i][j] = true;
            }
        }
        BFS(visited, m-1, n-1, grid, q);
    }
}
