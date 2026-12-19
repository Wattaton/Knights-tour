/*
 * Project 4, Knight's Tour
 * CSNE Intro to computer science II
 * 
 * Ryan Glen Schouweiler
 * 3/17/2022
 * 
 */

package edu.snu.csne.csne2543.project4;
import java.util.Scanner;


public class mainMethod{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("enter a number between 1 & 5 to choose which version of the tour you want to run:");
        System.out.println("1 is the first knight's tour");
        System.out.println("2 is the second knight's tour");
        System.out.println("3 is the third knight's tour");
        System.out.println("4 is the brute force tour ran 1000 times, might take a while");
        System.out.println("5 is the brute force tour ran until it covers the whole board");
        
        int choice = 0;
        if (input.hasNextInt()) {
            choice = input.nextInt();
        } else {
            System.out.println("invalid input, exiting program");
            System.exit(0);
        }

        switch(choice) {
            case 1:
            KnightsTour1 knight1 = new KnightsTour1();
            System.out.println(knight1.getCount());
            knight1.printBoard();
            break;
        
        case 2:
        // the second version of the knights tour object
            for(int k = 0; k < 1000; k++) {
                KnightsTour2 knight2 = new KnightsTour2((int) (Math.random() * 7), (int) (Math.random() * 7) );
                System.out.println(knight2.getCount());
            }
            break;
        
        case 3:
            for(int k = 0; k < 1000; k++) {
                KnightsTour3 knight3 = new KnightsTour3((int) (Math.random() * 7), (int) (Math.random() * 7) );
                System.out.println(knight3.getCount());
            }
            break;
        
        case 4:
            KnightsTourBrute[] knight4 = new KnightsTourBrute[1000];
            for(int k = 0; k < 1000; k++) {
                
                knight4[k] = new KnightsTourBrute((int) (Math.random() * 7), (int) (Math.random() * 7) );
                
                int answer1 = knight4[k].getCount();
                
                if( answer1 > 63) {
                    knight4[k].printBoard();
                    break;
                } else {
                    System.out.println("test #" + k + " reached " + answer1);
                }
                
            }
            break;
        case 5:
            KnightsTourBrute knight5;
            int answer = 0;
            while(answer != 64) {
                
                knight5 = new KnightsTourBrute((int) (Math.random() * 7), (int) (Math.random() * 7) );
                answer = knight5.getCount();
                
                if( answer > 63) {
                    System.out.println("final answer: " + answer);
                    knight5.printBoard();
                    break;
                } else {
                    System.out.println("recieved answer: " + answer);
                }
            }
            break;
        
        default:
            System.out.println("invalid number, exiting program");
        } 
    }
}
