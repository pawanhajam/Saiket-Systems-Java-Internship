import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class TextFileAnalyzer {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the file name: ");
        String fileName = input.nextLine();

        try {
            File file = new File(fileName);
            Scanner fileScanner = new Scanner(file);

            int lineCount = 0;
            int wordCount = 0;
            int characterCount = 0;

            StringBuilder fileContent = new StringBuilder();

            while (fileScanner.hasNextLine()) {

                String line = fileScanner.nextLine();

                lineCount++;

                // Count characters in the line
                characterCount += line.length();

                // Count words
                String trimmedLine = line.trim();

                if (!trimmedLine.isEmpty()) {
                    String[] words = trimmedLine.split("\\s+");
                    wordCount += words.length;
                }

                // Save the content for searching
                fileContent.append(line).append(" ");
            }

            fileScanner.close();

            System.out.println("\n===== FILE ANALYSIS =====");
            System.out.println("Total Lines: " + lineCount);
            System.out.println("Total Words: " + wordCount);
            System.out.println("Total Characters: " + characterCount);

            System.out.print("\nEnter a word to search: ");
            String searchWord = input.nextLine();

            String content = fileContent.toString().toLowerCase();
            String search = searchWord.toLowerCase();

            String[] allWords = content.split("\\W+");

            int foundCount = 0;

            for (String word : allWords) {
                if (word.equals(search)) {
                    foundCount++;
                }
            }

            if (foundCount > 0) {
                System.out.println(
                    "\"" + searchWord + "\" found " + foundCount + " time(s) in the file."
                );
            } else {
                System.out.println(
                    "\"" + searchWord + "\" was not found in the file."
                );
            }

        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found.");
        } catch (Exception e) {
            System.out.println("An error occurred while reading the file.");
        }

        input.close();
    }
}