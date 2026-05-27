import java.util.Scanner;

public class AIChatBot {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String input;

        System.out.println("AI ChatBot Started!");
        System.out.println("Type 'bye' to exit.");

        while (true) {

            System.out.print("You: ");
            input = sc.nextLine().toLowerCase();

            if (input.equals("hello")) {
                System.out.println("Bot: Hello! How can I help you?");
            }

            else if (input.equals("how are you")) {
                System.out.println("Bot: I am fine!");
            }

            else if (input.equals("your name")) {
                System.out.println("Bot: I am Java AI Bot.");
            }

            else if (input.equals("bye")) {
                System.out.println("Bot: Goodbye!");
                break;
            }

            else {
                System.out.println("Bot: Sorry, I don't understand.");
            }
        }

        sc.close();
    }
}