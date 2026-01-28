package com.rohan.game;

import java.util.Scanner;

public class app {
    public static void main(String[] args) {
        boolean playAgain = false;
        while(playAgain){
            String[] wordlist = {"java", "python", "kotlin", "javascript"};
            int maxTries = 6;
            wordGuessingGame game = new wordGuessingGame(wordlist, 5);
            game.play();
            System.out.println("Do you want to play again? (y/n)");
            Scanner scanner = new Scanner(System.in);
            String answer = scanner.nextLine();
            if(answer.equalsIgnoreCase("y")){
                playAgain = true;
            }else{
                System.out.println("Thank you for playing!");
                break;
            }
        }
        
    }
}
