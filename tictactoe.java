import java.util.Scanner;
 class Alish {
     static  char EMPTY = '-';
     static  char USER1 = 'x';
     static char USER2 = '0';

    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the size of the board ( 3 for 3x3, 4 for 4x4....): ");
        int boardsize = scanner.nextInt();

        char[][] board = new char[boardsize][boardsize];
        initializeBoard(board, boardsize);

        System.out.println("Welcome to " + boardsize + "x" + boardsize + " Tic Tac Toe!");
        printBoard(board, boardsize);

        boolean isUser1Turn = true;

        while (true) 
        {
            if (isUser1Turn) 
            {
                System.out.println("User 1's Turn (" + USER1 + ")");
                userMove(board, boardsize, USER1);
            } else 
            {
                System.out.println("User 2's Turn (" + USER2 + ")");
                userMove(board, boardsize, USER2);
            }

            printBoard(board, boardsize);

            if (checkWinner(board, boardsize, isUser1Turn ? USER1 : USER2)) 
            {
                System.out.println("User " + (isUser1Turn ? "1" : "2") + " wins!");
                break;
            } else if (isBoardFull(board, boardsize)) 
            {
                System.out.println("It's a draw!");
                break;
            }

            isUser1Turn = !isUser1Turn; // Switch turns
        }
    }
//parameterized method with no return type to initialize the board
    static void initializeBoard(char[][] board, int boardsize) 
     {
        for (int i = 0; i < boardsize; i++) 
        {
            for (int j = 0; j < boardsize; j++) 
            {
                board[i][j] = EMPTY;
            }
        }
    }
//parameterized method with no return type to print the board
    static void printBoard(char[][] board, int boardsize) 
     {
        for (int i = 0; i < boardsize; i++) 
        {
            for (int j = 0; j < boardsize; j++) 
            {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
//parameterized method with no return type to check valid user moves
    static  void userMove(char[][] board, int boardsize, char symbol) 
     {
        Scanner scanner = new Scanner(System.in);
        int row, col;
        while (true) 
        {
            System.out.print("Enter in which row to place(0 to "+(boardsize-1)+"):-");
            row = scanner.nextInt();
            System.out.print("Enter in which col to place(0 to "+(boardsize-1)+"):-");
            col = scanner.nextInt();

            if (row >= 0 && row < boardsize && col >= 0 && col < boardsize && board[row][col] == EMPTY) 
            {
                board[row][col] = symbol;
                break;
            } else {
                System.out.println("This move is not valid.");
            }
        }
    }
//parameterized method with boolean return type to check the winner
    static boolean checkWinner(char[][] board, int boardsize, char symbol) 
     {
        // check rows and columns
        for (int i = 0; i < boardsize; i++) {
            boolean rowWin = true;
            boolean colWin = true;
            for (int j = 0; j < boardsize; j++) 
            {
                if (board[i][j] != symbol) 
                {
                    rowWin = false;
                }
                if (board[j][i] != symbol) 
                {
                    colWin = false;
                }
            }
            if (rowWin || colWin) 
            {
                return true;
            }
        }

// check diagonals
        boolean mainDiagonalWin = true;
        boolean antiDiagonalWin = true;
        for (int i = 0; i < boardsize; i++) 
        {
            if (board[i][i] != symbol) 
            {
                mainDiagonalWin = false;
            }
            if (board[i][boardsize - 1 - i] != symbol) 
            {
                antiDiagonalWin = false;
            }
        }

        return mainDiagonalWin || antiDiagonalWin;
    }
//parameterized method with boolean return type to check is the board full
    static boolean isBoardFull(char[][] board, int boardsize) 
     {
        for (int i = 0; i < boardsize; i++) 
        {
            for (int j = 0; j < boardsize; j++) 
            {
                if (board[i][j] == EMPTY) 
                {
                    return false;
                }
            }
        }
        return true;
    }
}