package TicTacToe.src;
import java.util.Scanner;

public class TicTacToe {
    public static void initializeBoard(char[][] board)
    {
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                board[i][j]='-';
            }
        }
    }
    public static void displayBoard(char[][] board)
    {
        for(int i=0;i<board.length;i++)
        {
            for(int j=0;j<board[i].length;j++)
            {
                if(j<board[i].length-1)
                System.out.print(board[i][j]+" | ");
                 else
                    System.out.println(board[i][j]+" ");
            }
            if(i<board.length-1)
            System.out.println("----------");
        }
    }
    public static void placeMark(char[][] board,Scanner sc,char currPlayer)
    {

        while(true)
        {
            System.out.println("Player "+currPlayer +" is playing");
            System.out.println("Enter row(0-2)");
            int row=sc.nextInt();
            System.out.println("Enter column(0-2)");
            int col=sc.nextInt();
            if(row >= board.length || row < 0 ||col >= board[0].length || col < 0)
            {
                System.out.println("Invalid Position");
                continue;
            }
            if(board[row][col]=='-')
            {
                board[row][col]= currPlayer;
                break;
            }
            else
            {
                System.out.println("Cell Occupied");
                continue;
            }
            
        }
    }
    public static boolean Winner(char[][] board , char currPlayer)
    {
        for(int i=0;i<board.length;i++)
        {
            if(board[i][0] == currPlayer && board[i][1] == currPlayer && board[i][2] == currPlayer)
                return true;
            if(board[0][i] == currPlayer && board[1][i] == currPlayer && board[2][i] == currPlayer)
                return true;   
        }
        if(board[0][0] == currPlayer && board[1][1] == currPlayer && board[2][2] == currPlayer)
            return true;
        if(board[0][2] == currPlayer && board[1][1] == currPlayer && board[2][0] == currPlayer)
            return true;
      return false;
    }
    public static boolean isBoardFull(char[][] board)
    {
        for(int row=0;row<board.length;row++)
        {
            for(int col=0;col<board[0].length;col++)
            {
                if(board[row][col] =='-')
                {
                    return false;
                }

            }
        }
        return true;
    }
    public static void main(String[] args)
    {
      Scanner sc=new Scanner(System.in);
      char[][] board=new char[3][3];
      initializeBoard(board);
      char Player = 'X';
      displayBoard(board);
      while(true)
      {
        placeMark(board, sc , Player);
        displayBoard(board);
        if(Winner(board, Player))
        {
            System.out.println(Player +" Wins");
            displayBoard(board);
            break;
        }
        Player = (Player == 'X') ? 'O':'X';
        if(isBoardFull(board))
        {
            System.out.println("It's a Draw!!");
            displayBoard(board);
            break;
        }
      }

      
      
    }
    
}
