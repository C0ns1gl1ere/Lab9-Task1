package org.example;

class NullGenerator {
    static String getNullValue() {
        return null;
    }
}

public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("--- Program Start ---");

            String text = NullGenerator.getNullValue();

            System.out.println("Text length: " + text.length());

        } catch (NullPointerException e) {
            System.out.println("\n EXCEPTON CAUGHT:");
            System.out.println("The program tried to use an object that was null.");

            System.out.println("\n--- Technical Details (Stack Trace) ---");
            e.printStackTrace();

        } finally {
            System.out.println("\n--------------------------");
            System.out.println("Process finished successfully.");
        }
    }
}