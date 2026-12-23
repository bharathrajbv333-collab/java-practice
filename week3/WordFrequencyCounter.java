import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class WordFrequencyCounter {
    public static void main(String[] args) {
        String inputFile = "input.txt";
        String outputFile = "output.txt";
        HashMap<String, Integer> wordCountMap = new HashMap<>();

        // Create a sample input.txt if it doesn't exist yet (optional helper)
        try (BufferedWriter sampleWriter = new BufferedWriter(new FileWriter(inputFile))) {
            sampleWriter.write("Java collections make data management easy. ");
            sampleWriter.write("Java is great for building scalable applications with Java.");
        } catch (IOException e) {
            System.out.println("Error creating sample input file: " + e.getMessage());
        }

        // Read from input.txt and count word frequencies
        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Remove punctuation and convert to lowercase
                String cleaned = line.toLowerCase().replaceAll("[^a-z0-9\\s]", "");
                String[] words = cleaned.trim().split("\\s+");

                for (String word : words) {
                    if (!word.isEmpty()) {
                        wordCountMap.put(word, wordCountMap.getOrDefault(word, 0) + 1);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        // Write word frequencies to output.txt
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            writer.write("=== Word Frequency Report ===\n");
            for (Map.Entry<String, Integer> entry : wordCountMap.entrySet()) {
                writer.write(entry.getKey() + " : " + entry.getValue() + "\n");
            }
            System.out.println("Word frequency count written successfully to " + outputFile);
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}
