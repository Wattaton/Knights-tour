/*
 * Knight's tour 3, not far from the apple tree, project 4
 * 
 * Ryan Glen Schouweiler
 * Intro to Computer Science II
 * 
 */


package edu.snu.csne.csne2543.project4;



public class KnightsTour3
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
    KnightsTour3(int startX, int startY){
        currentRow = startY;
        currentColumn = startX;
    }
    
    //will return the number of moves the knights makes in a simulation
    int getCount() {
        // will be returned
        int moveCount = 0;
        // the move, ranging from 0-7, that the knight will perform

        //each time this function is called, a different starting point is used.
        
        
        //checks which moves are possible
        boolean[] canMove = new boolean[8];
        chessGrid[currentRow][currentColumn] = 1;
        for(int i = 1; i < 64; i++) {
            
            
            canMove = checkPossibleMoves(canMove);
            
            if(makeMove( canMove, moveCount, i) == -1) {
                break;
            } else {
             moveCount += 1;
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
            canMove[moveNumber] = this.checkMove( moveNumber, currentRow, currentColumn );
            
        }
        
        return canMove;
    }
    
    private int makeMove(boolean[] canMove, int moveCount, int iteration) {
        if(canMove[0] || canMove[1] || canMove[2] || canMove[3] || canMove[4] || canMove[5] || canMove[6] || canMove[7]) {
            
            //using the list of known possible moves,
            int knightsMove = this.bestMove( canMove, currentRow, currentColumn );
            
            if(knightsMove == 1997) {
                return -1;
            }
            // the knight moves
            currentRow += vertical[knightsMove];
            currentColumn += horizontal[knightsMove];
            // new space is marked
            chessGrid[currentRow][currentColumn] = iteration + 1;
            // A check to see if the counter is working and spaces are being covered.
            //System.out.println("this square holds: " + chessGrid[currentRow][currentColumn]);
            return 1;   
        }
        
        return -1;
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
            // if the move is impossible, its access score is set high
            if(!moves[f]) {
                accessScores[f] = 1997;
            // otherwise, the access score is taken from the chart
            } else if(moves[f]) {
                accessScores[f] = accessibility[cRow + vertical[f]][cColumn + horizontal[f]];
            }
        }
        for( int b = 0; b < 8; b++) {
         // checking for the lowest accessibility score
            if(moves[b] && accessScores[b] < valueTest) {
                mindex = b;
                valueTest = accessScores[b];
             // checks if the current highest value matches the second value
            } else if(moves[b] && accessScores[b] == valueTest) {
                
                if( compareMoves(b, mindex) == 0) {
                    mindex = b;
                    valueTest = accessScores[mindex];
                }
                
                
            }
        }
        return mindex;
    }

    
    private int compareMoves(int index1, int index2) {
        
        int tempRow1 = currentRow + vertical[index1];
        int tempColumn1 = currentColumn + horizontal[index1];
        int tempRow2 = currentRow + vertical[index2];
        int tempColumn2 = currentColumn + horizontal[index2];
        
        int score1 = 2000;  //accessibility[tempRow1][tempColumn1];
        int score2 = 2000; //accessibility[tempRow2][tempColumn2];
        // smallest accessibility score
        int value_Test1 = 1997;
        int value_Test2 = 1997;
        // index of the move with the lowest accessibility value
        //int min_index1 = 0;
        //int min_index2 = 0;


        for( int m = 0; m < 8; m++) {
            if (checkMove(m, tempRow1, tempColumn1)){
                 
                value_Test1 = accessibility[tempRow1 + vertical[m]][tempColumn1 + horizontal[m]];
                if (score1 > value_Test1){
                    score1 = value_Test1;
                    //min_index1 = m;
                }
            }
            if (checkMove(m, tempRow2, tempColumn2)){
                 
                value_Test2 = accessibility[tempRow2 + vertical[m]][tempColumn2 + horizontal[m]];
                if (score1 > value_Test2){
                    score1 = value_Test2;
                    //min_index2 = m;
                }
            }
        }
        
        
        if(score1 < score2) {
            return 0;
        } else {
            return 1;
        }
        
        
    }



}

