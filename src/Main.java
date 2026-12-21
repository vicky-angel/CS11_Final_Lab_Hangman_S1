// Victoria Xiao, 12th December, Hangman
// Create a hangman game which will tell users whether the letter is in the word and where it is.
// In the game, users try to guess the word in the least amount of tries.
// [insert collaborators/resources used]

import java.util.concurrent.ThreadLocalRandom;
import java.util.Scanner;
import java.util.Arrays;
import java.io.File;
import java.io.FileNotFoundException;


void main()throws FileNotFoundException {
    String[] words = readFile("HangmanWordsList.txt"); // Load word list once at the start
    String secretWord = pickRandomWord(words); // Call the getRandomWord method to choose a random secret word
    int wrongGuessCount = 0;
    int remainingGuesses = 7; // Gives the player 7 possible wrong guesses and counts down
    String[] word = secretWord.split(""); // Split secret word into an array for letter by letter comparison
    String[] guess = new String[word.length]; // Create string of dashes as an array
    for (int i = 0; i < word.length; i++) {
        guess[i] = "-";
    }
    boolean gameOver = false; // Set boolean expression which causes the game loop to run - stops when gameOver is true
    System.out.print("Welcome to Hangman\nYour word now looks like this: "); // Print welcome message
    for (int i = 0; i < guess.length; i++) { // Print the series of dashes
        System.out.print(guess[i]);
    }
    Scanner input = new Scanner(System.in); // Creates a scanner
    while (!gameOver) { // While loop that runs the game until winning or losing condition is met
        System.out.println("\nYou now have " + remainingGuesses + " guesses left."); // Print remainder guesses
        System.out.print("Your guess: ");
        String letterGuessed  = input.nextLine(); // Read user input
        if (letterGuessed.length() != 1 || !Character.isLetter(letterGuessed.charAt(0))){
            System.out.println("Invalid Guess. Please enter a single character."); // Check input so it's valid
        }
        else{
            letterGuessed = letterGuessed.toUpperCase(); // Convert guess to uppercase to compare with the secret word
            boolean found = false; // Boolean to check whether the letter is inside the word
            for (int i = 0; i<word.length; i++){ //Compare guess to every letter in the word array
                if (word[i].equals(letterGuessed)){
                    guess[i] = word[i]; // Replace the dash with the correctly guessed letter
                    found = true;
                }
            }
            if (found){ // If the letter is inside the word then print that the guess is correct
                System.out.println("That guess is correct.");
            }
            else{ // If the letter is not inside the word
                wrongGuessCount++; //Increments wrongGuessCount once
                remainingGuesses--; //Decrements remainingGuesses once
                System.out.println("There are no " + letterGuessed + "'s in this word.");
            }
        }
        if (Arrays.equals(guess, word)) { // Winning Condition
            gameOver = true; //Stops the while loop
            System.out.println("You win.");
        }
        else if (remainingGuesses == 0){ //Losing Condition
            gameOver = true; //Stops the while loop
            System.out.println("Yxou're completely hung.");
        }
        else{ // If neither winning nor losing condition is met
            System.out.print("Your guess now looks like this: ");
            for (int k = 0; k < guess.length; k++) {
                System.out.print(guess[k]); //Shows word that's currently guessed
            }
            System.out.print("\nYour hangman now looks like this: ");
            printHangman(wrongGuessCount);
        }
    }
    System.out.println("The word was: " + secretWord); //Reveal secret word at the end of the game
}

public static void printHangman(int wrongGuessCount){ // Graphic printed display of the hangman
    if (wrongGuessCount == 0){ //Hangman when there are no wrong guesses
        System.out.println("\n +-----+");
        System.out.println(" |     |");
        System.out.println("       |");
        System.out.println("       |");
        System.out.println("       |");
        System.out.println("       |");
        System.out.print("==========");
    }
    else if(wrongGuessCount == 1){ //Hangman with a head when 1 wrong guess is made
        System.out.println("\n +-----+");
        System.out.println(" |     |");
        System.out.println(" O     |");
        System.out.println("       |");
        System.out.println("       |");
        System.out.println("       |");
        System.out.print("==========");
    }
    else if(wrongGuessCount == 2){ //Hangman with an added neck when 2 wrong guesses are made
        System.out.println("\n +-----+");
        System.out.println(" |     |");
        System.out.println(" O     |");
        System.out.println(" |     |");
        System.out.println("       |");
        System.out.println("       |");
        System.out.print("==========");
    }
    else if(wrongGuessCount == 3){ //Hangman with an added torso when 3 wrong guesses are made
        System.out.println("\n +-----+");
        System.out.println(" |     |");
        System.out.println(" O     |");
        System.out.println(" |     |");
        System.out.println(" |     |");
        System.out.println("       |");
        System.out.print("==========");
    }
    else if(wrongGuessCount == 4){ //Hangman with an added left arm when 4 wrong guesses are made
        System.out.println("\n +-----+");
        System.out.println(" |     |");
        System.out.println(" O     |");
        System.out.println(" |     |");
        System.out.println("/|     |");
        System.out.println("       |");
        System.out.print("==========");
    }
    else if(wrongGuessCount == 5){ //Hangman with an added right arm when 5 wrong guesses are made
        System.out.println("\n +-----+");
        System.out.println(" |     |");
        System.out.println(" O     |");
        System.out.println(" |     |");
        System.out.println("/|\\    |");
        System.out.println("       |");
        System.out.print("==========");
    }
    else if(wrongGuessCount == 6){ //Hangman with an added left leg when 6 wrong guesses are made
        System.out.println("\n +-----+");
        System.out.println(" |     |");
        System.out.println(" O     |");
        System.out.println(" |     |");
        System.out.println("/|\\    |");
        System.out.println("/     |");
        System.out.print("==========");
    }
    else{ //Hangman with an added right leg when 7 wrong guesses are made
        System.out.println("\n +-----+");
        System.out.println(" |     |");
        System.out.println(" O     |");
        System.out.println(" |     |");
        System.out.println("/|\\    |");
        System.out.println("/ \\     |");
        System.out.print("==========");
    }
}

public static String pickRandomWord(String[] words) throws FileNotFoundException { //Chooses random word from array
    int randomIndex = ThreadLocalRandom.current().nextInt(0, words.length-1); //Finds a random index
    String randomWord = words[randomIndex]; //Chooses random word in array at the designated index
    return randomWord;
}

private static String[] readFile(String inputFilename) throws FileNotFoundException { //Converts file into an array
    File file = new File(inputFilename);
    Scanner scanner = new Scanner(file); //Opens a scanner to read the file
    int numberOfLines = countLinesInFile(inputFilename); //Counts number of lines in file to determine size of array
    String[] data = new String[numberOfLines]; //Creates an array the size of the file
    int index = 0;
    while (scanner.hasNextLine()) { //Loops when there are unread lines in file
        data[index++] = scanner.nextLine(); //Stores the next line in array and advances the index
    }
    scanner.close();
    return data; //Returns the array containing information from the file
}

private static int countLinesInFile(String inputFilename) throws FileNotFoundException {
    File file = new File(inputFilename);
    Scanner scanner = new Scanner(file); //Opens a scanner to count lines in file
    int lineCount = 0;
    while (scanner.hasNextLine()) { //Loops when there are unread lines in file
        lineCount++; //Increments the counter (for number of lines) by 1
        scanner.nextLine(); //Advances scanner to next line
    }
    scanner.close();
    return lineCount; //Returns the number of lines in file
}