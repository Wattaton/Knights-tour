/*
 * Project 4, Knight's Tour Brute, though the program is mute
 * CSNE Intro to computer science II
 * 
 * Ryan Glen Schouweiler
 * 3/17/2022
 * 
 */

package edu.snu.csne.csne2543.project4;

public class KnightsTourBrute
{
    
    private int currentRow = 0;
    private int currentColumn = 0;
    private int[][] chessGrid = new int[8][8];
    private final int[] horizontal = {2, 1, -1, -2, -2, -1, 1, 2};
    private final int[] vertical =  {-1, -2, -2, -1, 1, 2, 2, 1 };
    
    
    KnightsTourBrute(int startX, int startY){
        currentRow = startY;
        currentColumn = startX;
    }
    
    
    int getCount() {
        // will be returned

        // random start
        //currentRow = (int) (Math.random() * 7);
        //currentColumn = (int) (Math.random() * 7);

        int moveCount = 1;
        // the move, ranging from 0-7, that the knight will perform
        int randMoveChoice;
        //each time this function is called, a different starting point is used.
        
        
        //checks which moves are possible
        boolean[] canMove = new boolean[8];
        
        chessGrid[currentRow][currentColumn] = 1;
        for(int i = 1; i < 64; i++) {
            
            
            canMove = checkPossibleMoves(canMove);
            for(int j = 0; j < 16; j++) {
                randMoveChoice = (int) (Math.random() * 8);
                
                if(canMove[randMoveChoice]) {
                    currentRow += vertical[randMoveChoice];
                    currentColumn += horizontal[randMoveChoice];
                    // new space is marked
                    moveCount++;
                    chessGrid[currentRow][currentColumn] = moveCount;
                    
                    // System.out.println("made move #" + moveCount);
                    //breaks out of the loop as the list of possible moves is no longer accurate.
                    break;
                }
            }
            
        
        }
        
        
        
        return moveCount;
        
        
        
    }
    
    void printBoard() {
        for(int i = 0; i < 8; i++) {
            for( int k = 0; k < 8; k++) {
                System.out.print( "[" + this.chessGrid[i][k] + "]" );
            }
            System.out.println();
        }
    }
    
    
    
    
    private boolean[] checkPossibleMoves(boolean[] canMove) {
        
        for(int moveNumber = 0; moveNumber < 8; moveNumber++) {
            // will go through each move and see which are possible
            canMove[moveNumber] = this.checkMove( moveNumber );
            
        }
        
        return canMove;
    }
    
    
 // this method checks if the chosen move is on the board and if the space is untouched
    private boolean checkMove(int move) {
        
        boolean result = false;
        
        int rowToBe =  currentRow + vertical[move];
        int columnToBe = currentColumn + horizontal[move];
        
        // I need to check if the row is in range, if the column is in range, 
        // and if the space has a value of zero
        //ie, has not been touched yet
        if( (rowToBe >= 0 && rowToBe < 8) && (columnToBe >= 0 && columnToBe < 8) && chessGrid[rowToBe][columnToBe] == 0 ){
            result = true;
        }
        if(rowToBe < 0 || columnToBe < 0 || rowToBe > 7 || columnToBe > 7 || rowToBe == 8 || columnToBe == 8) {
            result = false;
        }
        
        return result;
    }
}
