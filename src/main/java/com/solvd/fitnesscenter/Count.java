package com.solvd.fitnesscenter;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Count {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        File inputFile = new File("article.txt");
        File outputFile = new File("output.txt");

        try {
            String content = FileUtils.readFileToString(inputFile, StandardCharsets.UTF_8);

            System.out.print("Enter the special word you want to count: ");
            String specialWord = scanner.nextLine();

            int count = StringUtils.countMatches(
                    StringUtils.lowerCase(content),
                    StringUtils.lowerCase(specialWord)
            );

            System.out.println("Search complete! Found '" + specialWord + "' " + count + " times.");

            String resultEntry = "Word: " + specialWord + " | Count: " + count + System.lineSeparator();
            FileUtils.writeStringToFile(outputFile, resultEntry, StandardCharsets.UTF_8, true);

            System.out.println("Results have been added to output.txt.");
        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
            System.out.println("Make sure 'article.txt' exists in the project folder!");
        } finally {
            scanner.close();
        }
    }
}
