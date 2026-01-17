package de.example;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        char[][] board = {
                {' ', ' ', ' '},
                {' ', ' ', ' '},
                {' ', ' ', ' '}
        };

        char player = 'X';
        boolean gameFinished = false;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Willkommen zu Tic-Tac-Toe!");

        while (!gameFinished)
        {
            printBoard(board);
            System.out.print("Spieler " + player + ", gib Reihe (0-2) und Spalte (0-2) ein: ");
            int row = scanner.nextInt();
            int col = scanner.nextInt();

            if (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == ' ')
            {
                board[row][col] = player;

                if (checkWin(board, player))
                {
                    printBoard(board);
                    System.out.println("Spieler " + player + " hat gewonnen!");
                    gameFinished = true;
                }
                else if (isBoardFull(board))
                {
                    printBoard(board);
                    System.out.println("Unentschieden!");
                    gameFinished = true;
                }
                else
                {
                    // Spieler wechseln
                    player = (player == 'X') ? 'O' : 'X';
                }
            }
            else
            {
                System.out.println("Ungültiger Zug! Bitte erneut versuchen.");
            }
        }

        scanner.close();
    }

    public static void printBoard(char[][] board)
    {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++)
        {
            System.out.print("| ");
            for (int j = 0; j < 3; j++)
            {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println("\n-------------");
        }
    }

    public static boolean checkWin(char[][] board, char player)
    {
        // Reihen und Spalten prüfen
        for (int i = 0; i < 3; i++)
        {
            if ((board[i][0] == player && board[i][1] == player && board[i][2] == player) ||
                    (board[0][i] == player && board[1][i] == player && board[2][i] == player))
            {
                return true;
            }
        }

        // Diagonalen prüfen
        if ((board[0][0] == player && board[1][1] == player && board[2][2] == player) ||
                (board[0][2] == player && board[1][1] == player && board[2][0] == player))
        {
            return true;
        }

        return false;
    }

    public static boolean isBoardFull(char[][] board)
    {
        for (int i = 0; i < 3; i++)
        {
            for (int j = 0; j < 3; j++)
            {
                if (board[i][j] == ' ')
                {
                    return false;
                }
            }
        }
        return true;
    }
}
