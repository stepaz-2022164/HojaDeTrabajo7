package main.java;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BinaryTree<Association<String, String>> dictionary = new BinaryTree<>();

        try {
            Scanner scanner = new Scanner(new File("diccionario.txt"));
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (!line.isEmpty()) {
                    line = line.replace("(", "").replace(")", "");
                    String[] parts = line.split(",");
                    if (parts.length == 2) {
                        String english = parts[0].trim().toLowerCase();
                        String spanish = parts[1].trim().toLowerCase();
                        dictionary.insert(new Association<>(english, spanish));
                    }
                }
            }
            scanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("No se encontró el archivo diccionario.txt");
        }

        System.out.println("Diccionario ordenado (In-order):");
        dictionary.inOrder();

        System.out.println("\nTraducción de texto.txt:");
        try {
            Scanner textScanner = new Scanner(new File("texto.txt"));
            while (textScanner.hasNext()) {
                String word = textScanner.next();
                String cleanWord = word.replaceAll("[^a-zA-Z]", "").toLowerCase();

                Association<String, String> searchAssoc = new Association<>(cleanWord, "");
                Association<String, String> result = dictionary.search(searchAssoc);

                if (result != null) {
                    System.out.print(result.getValue() + " ");
                } else {
                    System.out.print("*" + word + "* ");
                }
            }
            System.out.println();
            textScanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("No se encontró el archivo texto.txt");
        }
    }
}
