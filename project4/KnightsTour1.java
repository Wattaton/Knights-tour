/*
 * Knight's Tour 1
 * CSNE Intro to computer science II
 * 
 * Ryan Glen Schouweiler
 * 3/17/2022
 * 
 */

package edu.snu.csne.csne2543.project4;


class KnightsTour1
{
    // the starting position is randomized, just for fun/to prep for the brute force method
    private int currentRow = (int) (Math.random() * 7);
    private int currentColumn = (int) (Math.random() * 7);
    private int[][] chessGrid = new int[8][8];
    private final int[] horizontal = {2, 1, -1, -2, -2, -1, 1, 2};
    private final int[] vertical =  {-1, -2, -2, -1, 1, 2, 2, 1 };
    //default constructor
    
    
    //will return the number of moves the knights makes in a simulation
    int getCount() {
        // will be returned
        int moveCount = 1;
        // the 
        int moveNumber = 0;
        boolean canMove = false;
        // int checkCount = 0;
        chessGrid[currentRow][currentColumn] = 1;
        for(int i = 1; i < 64; i++) {
            
            while(!canMove) {
                // moveNumber = (int) (Math.random() * 7);
                canMove = this.checkMove( moveNumber, currentRow, currentColumn );
                if(moveNumber >= 7) {
                    canMove = false;
                    break;
                }else if(canMove) {
                    break;
                } else {
                    moveNumber++;
                }
            }
            if(canMove) {
                currentRow += vertical[moveNumber];
                currentColumn += horizontal[moveNumber];
                chessGrid[currentRow][currentColumn] = i + 1;
                System.out.println("this square holds: " + chessGrid[currentRow][currentColumn]);
                moveCount += 1;
                canMove = false;
            }
            
        
            moveNumber = 0;
        
        }
        
        return moveCount;
    }
   // this method checks if the chosen move is on the board and if the space is untouched
    private boolean checkMove(int move, int cRow, int cColumn) {
        
        boolean result = false;
        
        int rowToBe =  cRow + vertical[move];
        int columnToBe = cColumn + horizontal[move];
        
        // I need to check if the row is in range, if the column is in range, 
        // and if the space has a value of zero
        //ie, has not been touched yet
        if( (rowToBe >= 0 && rowToBe < 8) && (columnToBe >= 0 && columnToBe < 8) && chessGrid[rowToBe][columnToBe] == 0 ){
            result = true;
        }
        if(rowToBe < 0 || columnToBe < 0) {
            result = false;
        }
        
        return result;
    }
    
    void printBoard() {
        for(int i = 0; i < 8; i++) {
            for( int k = 0; k < 8; k++) {
                System.out.print( "[" + this.chessGrid[i][k] + "]" );
            }
            System.out.println();
        }
    }
    
}