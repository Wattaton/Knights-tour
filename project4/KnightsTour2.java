/*
 * Knight's tour 2, electric boogaloo, project 4
 * 
 * Ryan Glen Schouweiler
 * Intro to Computer Science II
 * 
 */


package edu.snu.csne.csne2543.project4;



public class KnightsTour2
{
    
    // the starting position is randomized, just for fun/to prep for the brute force method
    private int currentRow = 0;
    private int currentColumn = 0;
    private int[][] chessGrid = new int[8][8];
    private final int[] horizontal = {2, 1, -1, -2, -2, -1, 1, 2};
    private final int[] vertical =  {-1, -2, -2, -1, 1, 2, 2, 1 };
    private final int[][] accessibility = {{2,3,4,4,4,4,3,2}, 
                                           {3,4,6,6,6,6,4,3},
                                           {4,6,8,8,8,8,6,4},
                                           {4,6,8,8,8,8,6,4},
                                           {4,6,8,8,8,8,6,4},
                                           {4,6,8,8,8,8,6,4},
                                           {3,4,6,6,6,6,4,3},
                                           {2,3,4,4,4,4,3,2}};
    //default constructor
    KnightsTour2(int startX, int startY){
        currentRow = startY;
        currentColumn = startX;
    }
    
    //will return the number of moves the knights makes in a simulation
    int getCount() {
        // will be returned
        int moveCount = 1;
        // the move, ranging from 0-7, that the knight will perform
        int moveNumber = 0;
        //each time this function is called, a different starting point is used.
        
        
        //checks which moves are possible
        boolean[] canMove = new boolean[8];
        chessGrid[currentRow][currentColumn] = 1;
        for(int i = 1; i < 64; i++) {
            
            while(moveNumber <= 7) {
                // will go through each move and see which are possible
                canMove[moveNumber] = this.checkMove( moveNumber, currentRow, currentColumn );
                moveNumber++;
            }
            
            
            
            
            if(canMove[0] || canMove[1] || canMove[2] || canMove[3] || canMove[4] || canMove[5] || canMove[6] || canMove[7]) {
                
                //using the list of known possible moves,
                int knightsMove = this.bestMove( canMove, currentRow, currentColumn );
                
                if(knightsMove == 1997) {
                    break;
                }
                // the knight moves
                currentRow += vertical[knightsMove];
                currentColumn += horizontal[knightsMove];
                // new space is marked
                chessGrid[currentRow][currentColumn] = i + 1;
                // A check to see if the counter is working and spaces are being covered.
                //System.out.println("this square holds: " + chessGrid[currentRow][currentColumn]);
                moveCount += 1;
                
            }
            
        
            moveNumber = 0;
        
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
    
    // will find the best possible move out of the ones given
    private int bestMove(boolean[] moves, int cRow, int cColumn) {
        //false entries will have a value of 9
        int[] accessScores = new int[8];
        // smallest accessibility score
        int valueTest = 1997;
        // index of the move with the lowest accessibility value
        int mindex = 1997;
        for( int f = 0; f < 8; f++) {
            if(!moves[f]) {
                accessScores[f] = 1997;
            } else if(moves[f]) {
                accessScores[f] = accessibility[cRow + vertical[f]][cColumn + horizontal[f]];
            }
        }
        for( int b = 0; b < 8; b++) {
            if(moves[b] && accessScores[b] < valueTest) {
               mindex = b;
               valueTest = accessScores[b];
            }
        }
        return mindex;
    }
 
}
