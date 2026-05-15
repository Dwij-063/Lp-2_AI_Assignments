
import java.util.*;

class Assign3_N_Queen 
{

    int N;
    int[][] board;

    // For Branch & Bound
    boolean[] col;
    boolean[] diag1; // row-col
    boolean[] diag2; // row+col

    Assign3_N_Queen(int n) 
    {
        N = n;
        board = new int[N][N];

        col = new boolean[N];
        diag1 = new boolean[2*N];
        diag2 = new boolean[2*N];
    }

    // Print solution
    void print() 
    {
        for (int[] row : board) 
        {
            for (int x : row)
                System.out.print(x + " ");
            System.out.println();
        }
        System.out.println();
    }

    // 🔹 BACKTRACKING (simple check)
    boolean isSafeBT(int r, int c) 
    {
        // check column
        for (int i = 0; i < r; i++)
            if (board[i][c] == 1) return false;

        // left diagonal
        for (int i=r,j=c; i>=0 && j>=0; i--,j--)
            if (board[i][j]==1) return false;

        // right diagonal
        for (int i=r,j=c; i>=0 && j<N; i--,j++)
            if (board[i][j]==1) return false;

        return true;
    }

    void solveBT(int r) 
    {
        if (r == N) 
        {
            System.out.println("Backtracking Solution:");
            print();
            return;
        }

        for (int c = 0; c < N; c++) 
        {
            if (isSafeBT(r, c)) 
            {
                board[r][c] = 1;
                solveBT(r + 1);
                board[r][c] = 0; // backtrack
            }
        }
    }

    // 🔹 BRANCH & BOUND (optimized)
    void solveBB(int r)
    {
        if (r == N) 
        {
            System.out.println("Branch & Bound Solution:");
            print();
            return;
        }

        for (int c = 0; c < N; c++) 
        {
            if (!col[c] && !diag1[r-c+N] && !diag2[r+c]) 
            {

                board[r][c] = 1;
                col[c] = diag1[r-c+N] = diag2[r+c] = true;

                solveBB(r + 1);

                // backtrack
                board[r][c] = 0;
                col[c] = diag1[r-c+N] = diag2[r+c] = false;
            }
        }
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        Assign3_N_Queen obj = new Assign3_N_Queen(n);

        obj.solveBT(0);  // Backtracking
        obj.solveBB(0);  // Branch & Bound
    }
}