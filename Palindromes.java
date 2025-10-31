import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Program that reads names/assignments from a file, converts
 * them into a 2d array and exports it to a csv file.
 *
 * @author Jack
 * @version 1.0
 * @since 2025-10-24
 */
public final class Palindromes {

    /** Private constructor to prevent instantiation. */
    private Palindromes() {
        throw new IllegalStateException("Utility Class");
    }

    /**
     * Returns true/false based on if the word is a palindrome or not.
     * @param palindrome array containing characters of palindrome string
     * @return if word is palindrome or not
     */
    public static boolean checkIsPalindrome(final String[] palindrome) {
        // Initialize min and max
        int min = 0;
        int max = palindrome.length - 1;

        // Initialize isPalindrome boolean
        boolean isPalindrome = true;

        // Loop through both ends of palindrome to center, comparing each character
        while (min < max && isPalindrome) {
            // Set isPalindrome to false if characters dont match
            if (!palindrome[min].equalsIgnoreCase(palindrome[max])) {
                isPalindrome = false;
            }
            // Bring checker indexes closer to center until loop breaks
            max -= 1;
            min += 1;
        }

        return isPalindrome;
    }

    /**
     * Returns array, each element being a line in file.
     * @param file file content
     * @return array of lines
     */
    public static String[] fileToArray(final File file) {
        try {
            // Initialize scanner and array list
            Scanner fileScanner = new Scanner(file);
            ArrayList<String> arrayToReturn = new ArrayList<>();

            // Read each line and add to array list
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                arrayToReturn.add(line);
            }

            //Close scanner
            fileScanner.close();

            // Convert array list to array and return
            String[] linesArray = new String[arrayToReturn.size()];
            for (int i = 0; i < linesArray.length; i++) {
                linesArray[i] = arrayToReturn.get(i);
            }
            return linesArray;
        } catch (FileNotFoundException error) {
            // Print error message if file not found
            System.out.println(
                "\nError: A crucial file was not found."
                + " Please ensure it exists in the same directory."
            );
            return new String[0];
        }
    }

    /**
     * Compile list of palindromes and non palindromes.
     * @param input input file name
     * @return 2d array of palindrome list and non palindrome list
     */
    public static String[][] checkFile(final String input) {
        // Initialize array lists using input file
        File inputFile = new File(input);
        String[] content = fileToArray(inputFile);
        ArrayList<String> palindrome = new ArrayList<>();
        ArrayList<String> nonPalindrome = new ArrayList<>();

        // Perform search to find palindromes
        for (String line : content) {
            // Create array of word
            String[] lineAsArray = line.split("");
            // Check if array is palindrome, then add to appropriate group
            if (checkIsPalindrome(lineAsArray)) {
                palindrome.add(line);
            } else {
                nonPalindrome.add(line);
            }
        }

        // Convert to arrays and return both combined into a 2d array
        String[] palindromeArray = new String[palindrome.size()];
        for (int i = 0; i < palindromeArray.length; i++) {
            palindromeArray[i] = palindrome.get(i);
        }
        String[] nonPalindromeArray = new String[nonPalindrome.size()];
        for (int i = 0; i < nonPalindromeArray.length; i++) {
            nonPalindromeArray[i] = nonPalindrome.get(i);
        }
        String[][] information = {palindromeArray, nonPalindromeArray};
        return information;
    }

    /**
     * Function to return lists of palindromes and non palindromes.
     * @param outputFileName string name of output file
     * @param information 2d array containing palindromes and non palindromes
     * @return list of palindromes/non palindromes
     */
    public static void writeToFile(final String outputFileName,
            final String[][] information) {
        // Initialize palindromes and non palindromes
        String[] palindrome = information[0];
        String[] nonPalindrome = information[1];
        
        // Create file writer and write averages, then each word in each list
        try {
            FileWriter writer = new FileWriter(outputFileName);

            writer.write("\nPalindromes (avg length: " + averageLength(palindrome) + "): ");
            for (String word : palindrome) {
                writer.write(word + ", ");
            }

            writer.write("\nNon-Palindromes (avg length: " + averageLength(nonPalindrome) + "): ");
            for (String word : nonPalindrome) {
                writer.write(word + ", ");
            }
            writer.close();
        } catch (IOException e) {
            // Print error in case file cannot be written to
            System.out.println("There was an error with writing to file "
            + outputFileName);
        }
    }

    /** Calculates average length of words in an array. */
    public static double averageLength(String[] words) {
        // Get average length of words by adding and dividing by lengths
        if (words.length == 0) return 0;
        int total = 0;
        for (String word : words) {
            total += word.length();
        }
        return (double) total / words.length;
    }

    /**
     * Main entry point.
     * @param args command-line arguments (not used)
     */
    public static void main(final String[] args) {

        // Initialize file names
        String inputFileName = "palindromes.txt";
        String outputFileName = "output.txt";

         // Let user know file is being read
        System.out.println("Reading file " + inputFileName + "...");

        // Get palindrome and non palindrome lists
        String[][] information = checkFile(inputFileName);
        String[] palindrome = information[0];
        String[] nonPalindrome = information[1];

        // Notify user file was read successfully
        System.out.println("File was read successfully, results:");

        // Let user know average lengths, and lists
        System.out.print("\nPalindromes (avg length: " + averageLength(palindrome) + "): ");
        for (String word : palindrome) {
            System.out.print(word + ", ");
        }

        System.out.print("\nNon-Palindromes (avg length: " + averageLength(nonPalindrome) + "): ");
        for (String word : nonPalindrome) {
            System.out.print(word + ", ");
        }

        // Let user know output file is being written to
        System.out.println("\n\nNow writing to file " + outputFileName);

        // Write lists and averages to file
        writeToFile(outputFileName, information);
    }
}
