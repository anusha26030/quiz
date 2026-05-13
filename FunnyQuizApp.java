
import java.util.Scanner;

class Question {
    String question;
    String[] options;
    int correctAnswer;

    Question(String question, String[] options, int correctAnswer) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }
}

public class FunnyQuizApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Funny Quiz Questions
        Question[] quiz = {

            new Question(
                "Why did the student eat his homework?",
                new String[]{
                    "1. He was hungry",
                    "2. Teacher said it was a piece of cake",
                    "3. Dog refused to eat it",
                    "4. He likes paper"
                },
                2
            ),

            new Question(
                "What do you call a sleeping bull?",
                new String[]{
                    "1. Bulldozer",
                    "2. Cow",
                    "3. Bull sleeper",
                    "4. Lazy animal"
                },
                1
            ),

            new Question(
                "Why don’t programmers like nature?",
                new String[]{
                    "1. Too many bugs",
                    "2. No WiFi",
                    "3. Too much sunlight",
                    "4. Trees block signal"
                },
                1
            ),

            new Question(
                "Which animal is the best at coding?",
                new String[]{
                    "1. Cat",
                    "2. Python",
                    "3. Lion",
                    "4. Monkey"
                },
                2
            ),

            new Question(
                "What happens if you drink coffee before sleep?",
                new String[]{
                    "1. You dream fast",
                    "2. Sleep drinks you",
                    "3. You stay awake",
                    "4. Nothing"
                },
                3
            )
        };

        int score = 0;
        int[] userAnswers = new int[quiz.length];

        System.out.println("===== FUNNY QUIZ GAME =====");

        // Display Questions
        for (int i = 0; i < quiz.length; i++) {

            System.out.println("\nQuestion " + (i + 1));
            System.out.println(quiz[i].question);

            for (String option : quiz[i].options) {
                System.out.println(option);
            }

            // Timer Start
            long startTime = System.currentTimeMillis();

            System.out.print("Enter your answer (1-4): ");
            int answer = sc.nextInt();

            long endTime = System.currentTimeMillis();

            // Time taken
            long timeTaken = (endTime - startTime) / 1000;

            // 10 seconds timer
            if (timeTaken > 10) {
                System.out.println("⏰ Time Up! Too slow!");
                userAnswers[i] = 0;
            } else {
                userAnswers[i] = answer;

                if (answer == quiz[i].correctAnswer) {
                    System.out.println("✅ Correct!");
                    score++;
                } else {
                    System.out.println("❌ Wrong!");
                }
            }
        }

        // Final Result
        System.out.println("\n===== FINAL RESULT =====");
        System.out.println("Your Score: " + score + "/" + quiz.length);

        // Funny result message
        if (score == quiz.length) {
            System.out.println("😂 You are the King/Queen of Funny Quizzes!");
        } else if (score >= 3) {
            System.out.println("😎 Nice! You are pretty funny!");
        } else {
            System.out.println("🤣 Better luck next time!");
        }

        // Answer Summary
        System.out.println("\n===== ANSWER SUMMARY =====");

        for (int i = 0; i < quiz.length; i++) {

            System.out.println("\n" + quiz[i].question);

            if (userAnswers[i] == quiz[i].correctAnswer) {
                System.out.println("Your Answer: Correct");
            } else {
                System.out.println("Your Answer: Incorrect");
                System.out.println("Correct Option: " + quiz[i].correctAnswer);
            }
        }

        sc.close();
    }
}
