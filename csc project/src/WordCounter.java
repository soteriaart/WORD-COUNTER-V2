import java.util.Scanner;

public class WordCounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String text = scanner.nextLine();   // <-- reads what you type in VS Code

        String[] words = text.trim().split("\\s+");
        int wordCount = words.length;

        System.out.println("Text: " + text);
        System.out.println("Word count: " + wordCount);

        scanner.close();
    }
}
