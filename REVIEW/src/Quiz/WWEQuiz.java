package Quiz;

import java.util.Scanner;

public class WWEQuiz {
    public static void main(String[] args) {
        // Questions and Answers
        String[] questions = {
            "Who is known as 'The Rock' in WWE?",
            "What is the finishing move of John Cena?",
            "Which WWE event is known as 'The Grandest Stage of Them All'?",
            "Who is known as 'The Deadman' in WWE?",
            "Which WWE Hall of Famer is also known as 'The Nature Boy'?",
            "Who is the current WWE Universal Champion?",
            "Which tag team is known for using the '3D' finishing move?",
            "What is the nickname of Paul Heyman?",
            "Who is the 'Big Red Machine' in WWE?",
            "Which female wrestler is known as 'The Man'?",
            "Who holds the record for the most Royal Rumble victories?",
            "What is the real name of Triple H?",
            "Which WWE event features the match type 'Hell in a Cell'?",
            "Who is known for the catchphrase 'YES!'?",
            "What is the signature move of Randy Orton?",
            "Who is the current WWE Raw Women's Champion?",
            "Which legendary tag team is known for the 'Legion of Doom'?",
            "What is the hometown of WWE superstar Roman Reigns?",
            "Who is known as the 'Heartbreak Kid'?",
            "Which WWE pay-per-view event traditionally takes place in January?"
        };

        String[] options = {
            "A. John Cena\nB. Stone Cold Steve Austin\nC. The Rock\nD. Roman Reigns",
            "A. Attitude Adjustment\nB. RKO\nC. F5\nD. Pedigree",
            "A. WrestleMania\nB. SummerSlam\nC. Royal Rumble\nD. Survivor Series",
            "A. Kane\nB. The Undertaker\nC. Bray Wyatt\nD. Edge",
            "A. Ric Flair\nB. Hulk Hogan\nC. Bret Hart\nD. Shawn Michaels",
            "A. Roman Reigns\nB. Seth Rollins\nC. Brock Lesnar\nD. Bobby Lashley",
            "A. The Usos\nB. The New Day\nC. The Hardy Boyz\nD. Dudley Boyz",
            "A. The Advocate\nB. The Enforcer\nC. The Mastermind\nD. The Strategist",
            "A. Kane\nB. The Undertaker\nC. Big Show\nD. Mark Henry",
            "A. Becky Lynch\nB. Charlotte Flair\nC. Sasha Banks\nD. Bayley",
            "A. Stone Cold Steve Austin\nB. The Rock\nC. John Cena\nD. Triple H",
            "A. Paul Levesque\nB. Mark Calaway\nC. Kurt Angle\nD. Dwayne Johnson",
            "A. SummerSlam\nB. WrestleMania\nC. Survivor Series\nD. Hell in a Cell",
            "A. Daniel Bryan\nB. Seth Rollins\nC. Roman Reigns\nD. CM Punk",
            "A. RKO\nB. Attitude Adjustment\nC. Sweet Chin Music\nD. Stone Cold Stunner",
            "A. Charlotte Flair\nB. Sasha Banks\nC. Becky Lynch\nD. Ronda Rousey",
            "A. The Hardy Boyz\nB. The Dudley Boyz\nC. The New Age Outlaws\nD. The Rock 'n' Roll Express",
            "A. Pensacola, Florida\nB. San Francisco, California\nC. Pensacola, California\nD. San Francisco, Florida",
            "A. Shawn Michaels\nB. Bret Hart\nC. Kurt Angle\nD. Chris Jericho",
            "A. Royal Rumble\nB. Money in the Bank\nC. TLC: Tables, Ladders & Chairs\nD. Fastlane"
        };

        char[] correctAnswers = {'C', 'A', 'A', 'B', 'A', 'C', 'D', 'A', 'A', 'C', 'A', 'A', 'C', 'A', 'C', 'A', 'C', 'D', 'A', 'B', 'A'};

        // Quiz Logic
        Scanner scanner = new Scanner(System.in);
        int score = 0;

        for (int i = 0; i < questions.length; i++) {
            System.out.println("Question " + (i + 1) + ": " + questions[i]);
            System.out.println(options[i]);
            System.out.print("Your answer: ");
            char userAnswer = scanner.next().toUpperCase().charAt(0);

            if (userAnswer == correctAnswers[i]) {
                System.out.println("Correct!\n");
                score++;
            } else {
                System.out.println("Incorrect. The correct answer is " + correctAnswers[i] + ".\n");
            }
        }

        // Display Final Score
        System.out.println("Quiz complete! Your final score is: " + score + " out of " + questions.length);

        // Close Scanner
        scanner.close();
    }
}
