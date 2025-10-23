public class ratinmze {

    public static boolean checker(int maze[][], int x , int y, int sol[][]){
        int n = maze.length;
        if(x < 0 || x >= n || y < 0 || y >= n){
            return false;
        }
        if(maze[x][y] == 0 || sol[x][y] == 1){
            return false;
        }
        return true;
    }
     public static void solve(int x, int y,int maze[][], int sol[][]){
        int n = maze.length;
        if(x == n-1 && y == n-1){
            for(int i = 0 ; i < n ; i++){
                for(int j = 0 ; j < n; j++){
                    System.out.print(sol[i][j] + " ");
                }
                System.out.println();
            }
            System.out.println("--------");
            return;
        }


        // checkers 

        // left
        if(checker(maze, x, y-1, sol)){
            sol[x][y-1] = 1;
            solve(x, y-1, maze, sol);
            sol[x][y-1] = 0;
        }
        // right
        if(checker(maze, x, y+1, sol)){
            sol[x][y+1] = 1;
            solve(x, y+1, maze, sol);
            sol[x][y+1] = 0;
        }
        // up
        if(checker(maze, x-1, y, sol)){
            sol[x-1][y] = 1;
            solve(x-1, y, maze, sol);
            sol[x-1][y] = 0;
        }
        // down
        if(checker(maze, x+1, y, sol)){
            sol[x+1][y] = 1;
            solve(x+1, y, maze, sol);
            sol[x+1][y] = 0;
        }

     }
    public static void main(String[] args) {
        int maze[][] = {{1,0,0,0},{1,1,0,0},{0,1,0,0},{1,1,1,1}};
        int n = 4;
        int sol[][] = {{0,0,0,0},{0,0,0,0},{0,0,0,0},{0,0,0,0}};
        sol[0][0] = 1;
        solve(0, 0, maze, sol);

    }
}
