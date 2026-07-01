import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter name");
        String name = sc.nextLine();
        System.out.println("\nWelcome " + name + " to the Quiz App!");

        Question q1 = new Question(
                "What is the capital of India?",
                new String[]{"A. Mumbai", "B. Delhi", "C. Chennai", "D. Kolkata"},
                "B"
        );

        Question q2 = new Question(
                "What is 2 + 2?",
                new String[]{"A. 4", "B. 5", "C. 6", "D. 7"},
                "A"
        );

        Question q3 = new Question(
                "Jav[a is a?",
                new String[]{"A. Database", "B. Browser", "C. Programming Language", "D. Operating System"},
                "C"
        );

        Question q4 = new Question(
                "what is 9+8?",
                new String[]{"A.10","B.17","C.19","D.20"},
                "B"
        );

        Question q5 = new Question(
                "how are you?",
                new String[]{"A.good","B.nice","C.great","D.fcuk"},
                "A"
        );

        Question q6 = new Question(
                "lion is a?",
                new String[]{"A.Animal","B.Dog","C.Wild animal","D.mammal"},
                "C"
        );

        Question[] quiz = {q1, q2, q3, q4, q5, q6};

        int score = 0;

        for (Question q : quiz) {

            System.out.println("\n" + q.question);

            for (String option : q.options) {
                System.out.println(option);
            }

            String answer = sc.nextLine();

            if (answer.equalsIgnoreCase(q.correctAnswer)) {
                score++;
            }
        }

        System.out.println("\nQuiz Completed!");
        System.out.println("Score: " + score + "/" + quiz.length);
        System.out.println("\nQuiz Completed!");
        System.out.println("Name: " + name);
        System.out.println("Score: " + score + "/" + quiz.length);
        ScoreManager.saveScore(name, score);

        if(score >= 4) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }
    }
}