import java.util.Scanner;
import java.util.*;

// This class designs the ToadsAndFrogs game by extending the AbstractStrategyGame class.

public class ToadsAndFrogs extends AbstractStrategyGame {

    public static final char PLAYER_1_TOKEN = 'T';
    public static final char PLAYER_2_TOKEN = 'F';
    public static final int PLAYER_1 = 1;
    public static final int PLAYER_2 = 2;
    public static final int TIE = 0;

    
    private char[] board;
    private boolean is1Turn;
    private boolean gameOver;
    private boolean is1Winner;
    private boolean is2Winner;
    private boolean isTie;
    private boolean isAnotherMoveT;
    private boolean isAnotherMoveF;
    private boolean outOfBounds;
    private int stunnedPieceIndexT;
    private int stunnedPieceIndexF;


    // This constructor constructs the attributes for playing Toads and Frogs.
    public ToadsAndFrogs() {
        this.board = new char[]{'T','T','X','X','X','F','F'};
        this.is1Turn = true;
        this.gameOver = false;
        this.is1Winner = false;
        this.is2Winner = false;
        this.isTie = false;
        this.isAnotherMoveT = true;
        this.isAnotherMoveF = true;
        this.outOfBounds = false;
        this.stunnedPieceIndexT = -1;
        this.stunnedPieceIndexF = -1;

    }

    /* 
    Behavior: This method gives the instructions for playing the game.
    Exceptions: None thrown.
    Returns: String
    Parameters: None
    */
    public String instructions() {

        String result = "";
        result += "Player 1 is Toad and goes first. Player 2 is Frog.\n";
        result += "Choose where to play by entering the index\n";
        result += "you wish to move at. Spaces shown as X are empty.\n";
        result += "A character that hops over another is stunned for one move.\n";
        result += "A character can only hop over another different type of character.\n";
        result += "It cannot hop over its own type of piece or over a null ('X') field.\n";
        result += "Keep in mind that the game is indexed from 0, so if you want to move\n";
        result += "a piece, be sure you are counting from zero upwards\n"; 
        result += "since that is the starting index.\n";
        result += "The game ends when one player has nowhere else to move\n";
        result += "in which the other player wins.";
        return result;

    }

    /*
    Behavior: This method outputs our playing environment.
    Exceptions: None thrown.
    Returns: String
    Parameters: None
    */
    public String toString() {
        String result = "";
        for (int i = 0; i < board.length; i++) {
            result += board[i];
        }
        return result;
    }



    /*
    Behavior: This method will get who won the game.
    Exceptions: None.
    Returns: int. 1 if Player 1 wins, 2 if Player 2 wins, and 0 for a tie. Otherwise,
    it returns -1 if no one is a winner or if there is no draw.
    Parameters: None
    */
    public int getWinner() {

        if (this.is1Winner) {
            return 1;
        }
        else if (this.is2Winner) {
            return 2;
        }
        else if (this.isTie) {
            return 0;
        }
        else {
            return -1;
        }

    }

    /*
    Behavior: This method will get the current player's turn.
    Exceptions: None.
    Returns: int.
    Parameters: None
    */
    public int getNextPlayer() {

        if (isGameOver()) {
            return -1;
        }
        if(this.is1Turn) {
            return PLAYER_1;
        } else {
            return PLAYER_2;
        }


    }

    /*
    Behavior: This method will get the next move from the user.
    Exceptions: If String input is null, throw IllegalArgumentException.
    Returns: String.
    Parameters: Scanner input to get user input.
    */
    public String getMove(Scanner input) {
        if (input == null) {
            throw new IllegalArgumentException();
        }

        System.out.print("Which index do you wish to move at? ");
        return Integer.toString(input.nextInt());

    }
    


    /*
    Behavior: This method will make the move that the user has prompted to make. 
    It also checks if the user
    can make another move and if they cannot 
    then the game ends.
    If a piece hops over another type of piece, the piece that hopped will
    be stunned for one turn.
    Exceptions: If the index is not equal to the user's character (frog or toad), or if the index
    is out of bounds, or if the index is less than zero, 
    or if the user tries to jump over their own
    animal species (toad jumping over toad, vice versa), 
    or if the user tries using their stunned character,
    or if the passed in String index is null or empty,

    then throw an IllegalArgumentException.
    Returns: Void.
    Parameters: String index, so the user can tell which character they want to move.
    */
    @Override
    public void makeMove(String index) {

        if (index == null || index == "") {
            throw new IllegalArgumentException();
        }

        int indexArray = Integer.parseInt(index);


        if (indexArray >= board.length || indexArray < 0 || board[indexArray] == 'X') {
            throw new IllegalArgumentException();
        }

        if (this.is1Turn) { 

                if (board[indexArray] != 'T' || board[indexArray+1] == 'T') {
                    throw new IllegalArgumentException();

                }

                if ((indexArray+1) >= board.length) {
                    throw new IllegalArgumentException();
                }

                if (indexArray == this.stunnedPieceIndexT) {
                        throw new IllegalArgumentException();
                }
                

                if (board[indexArray+1] == 'X') {
                    board[indexArray+1] = board[indexArray];
                    board[indexArray] = 'X';
                    this.stunnedPieceIndexT = -1;
        
                }

                else if (board[indexArray+2] == 'T' || board[indexArray+2] == 'F') {
                    throw new IllegalArgumentException();
                }

                else if (board[indexArray+1] != 'X' && board[indexArray+1] != 'T' 
                && board[indexArray+2] == 'X') {

                    board[indexArray+2] = board[indexArray];
                    board[indexArray] = 'X';
                    this.stunnedPieceIndexT = (indexArray+2);

                }

                if(this.isAnotherMoveF) {
                    int otherValueIndex = -1;

                    for (int i = 1; i < (board.length); i++) {
                        if (board[i] == 'F' && i != this.stunnedPieceIndexF) {
                            otherValueIndex = i;
                        }
                    }

                    if (otherValueIndex != -1) {

                        if ((otherValueIndex - 1) <= 0) {
                            this.isAnotherMoveF = false;
                        }
                    }
                    else {
                        this.isAnotherMoveF= false;
                    }

                    
                }


                if (!this.isAnotherMoveF) {
                    this.gameOver = true;
                    this.is1Winner = true;
                }


                this.is1Turn = !this.is1Turn;

        }

            else if (!this.is1Turn) {

                if (board[indexArray] != 'F' || board[indexArray-1] == 'F') {
                    throw new IllegalArgumentException();
                }

                if ((indexArray - 1) <= 0) {
                    throw new IllegalArgumentException();
                }

                if (indexArray == this.stunnedPieceIndexF) {
                        throw new IllegalArgumentException();
                }

                if (board[indexArray-1] == 'X') {
                    board[indexArray-1] = board[indexArray];
                    board[indexArray] = 'X';
                    this.stunnedPieceIndexF = -1;

                }

                else if (board[indexArray-2] == 'F' || board[indexArray-2] == 'T') {
                    throw new IllegalArgumentException();
                }

                else if (board[indexArray-1] != 'X' 
                && board[indexArray-1] != 'F' && board[indexArray-2] == 'X') {

                    board[indexArray-2] = board[indexArray];
                    board[indexArray] = 'X';
                    this.stunnedPieceIndexF = (indexArray-2);
                    
                }

                if(this.isAnotherMoveT) {
                    int otherValueIndex = -1;

                    for (int i = 0; i < (board.length - 1); i++) {
                        if (board[i] == 'T' && i != this.stunnedPieceIndexT) {
                            otherValueIndex = i;
                        }
                    }

                    if (otherValueIndex != -1) {
                        if ((otherValueIndex+1) >= board.length) {
                            this.isAnotherMoveT = false;    
                        }

                    }
                    else {
                        this.isAnotherMoveT=false;
                    }

                }


                if (!this.isAnotherMoveT) {
                    this.gameOver = true;
                    this.is2Winner = true;
                }

                this.is1Turn = !this.is1Turn;


            }

    
}


}