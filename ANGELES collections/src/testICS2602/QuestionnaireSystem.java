//QUESTIONNAIRE SYSTEM
package testICS2602;
import java.util.Scanner;

public class QuestionnaireSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Questionnaire System!");
        System.out.println("Please answer the following questions:");

        // Define your questions here
        String[] questions = {
            "1. What is your name?",
            "2. How old are you?",
            "3. Where are you from?"
        };

        String[] answers = new String[questions.length];

        for (int i = 0; i < questions.length; i++) {
            System.out.println(questions[i]);
            answers[i] = scanner.nextLine();
        }

        System.out.println("\nThank you for answering the questions. Here are your responses:");

        for (int i = 0; i < questions.length; i++) {
            System.out.println(questions[i] + " " + answers[i]);
        }

        scanner.close();
    }
}
