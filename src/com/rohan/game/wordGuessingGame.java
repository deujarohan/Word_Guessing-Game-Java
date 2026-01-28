package com.rohan.game;

import java.util.Random;
import java.util.Scanner;

public class wordGuessingGame {
    private String wordToGuess;
    private char[] guessedLetters;
    private int attempts;
    
    public wordGuessingGame(String[] wordlist, int maxTries) {
        Random random = new Random();
        this.wordToGuess = wordlist[random.nextInt(wordlist.length)];
        this.guessedLetters = new char[this.wordToGuess.length()];
        for (int i = 0; i < this.guessedLetters.length; i++) {
            this.guessedLetters[i] = '_';
        }
        this.attempts = maxTries;
    }

    public void play(){
        Scanner scanner = new Scanner(System.in);
        boolean youWon = false;
        while (attempts > 0 && !youWon) {
            // System.out.println("Word to guess: " + wordToGuess);
            System.out.println(guessedLetters);
            System.out.println("Attempts left: " + attempts);
            System.out.print("Current word: ");
            char guess = scanner.nextLine().toLowerCase().charAt(0);
            if(guessProcess(guess)){
                System.out.println("Correct guess!"); 
                if (new String(guessedLetters).equals(wordToGuess)) {
                    System.out.println("Congratulat ions! You've guessed the word: " + wordToGuess);
                    youWon = true;
                }
            } else {
                System.out.println("Incorrect guess!");
                attempts--;
            }
            if(!youWon){
                System.out.println("Game Over! The word was: " + wordToGuess);
            }
        }
    }

    private boolean guessProcess(char letter) {
        boolean found = false;
        for (int i = 0; i < this.wordToGuess.length(); i++) {
            if(wordToGuess.charAt(i) == letter) {
                guessedLetters[i] = letter;
                found = true;
                break;
            }
        }
        return found;
    }
}
