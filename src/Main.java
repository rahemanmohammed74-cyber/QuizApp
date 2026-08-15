import java.util.Scanner;
import java.util.Arrays;
import java.util.Collections;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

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
                "Java is a?",
                new String[]{"A. Database", "B. Browser", "C. Programming Language", "D. Operating System"},
                "C"
        );

        Question q4 = new Question(
                "What is 9 + 8?",
                new String[]{"A. 10", "B. 17", "C. 19", "D. 20"},
                "B"
        );

        Question q5 = new Question(
                "Which keyword is used to create a class in Java?",
                new String[]{"A. class", "B. create", "C. new", "D. object"},
                "A"
        );

        Question q6 = new Question(
                "Which animal is known as the king of the jungle?",
                new String[]{"A. Elephant", "B. Dog", "C. Lion", "D. Leopard"},
                "C"
        );

        Question[] quiz = {q1, q2, q3, q4, q5, q6};

        String name = "";

        while (true) {

            System.out.println("\n================================");
            System.out.println("          JAVA QUIZ APP");
            System.out.println("================================");
            System.out.println("1. Start Quiz");
            System.out.println("2. View Previous Scores");
            System.out.println("3. View Highest Score");
            System.out.println("4. Exit");
            System.out.println("================================");
            System.out.print("Enter your choice: ");

            String choice = sc.nextLine().trim();

            if (choice.equals("1")) {

                System.out.print("\nEnter your name: ");
                name = sc.nextLine().trim();

                if (name.isEmpty()) {
                    name = "Player";
                }

                String playAgain = "Y";

                while (playAgain.equalsIgnoreCase("Y")) {

                    Collections.shuffle(Arrays.asList(quiz));

                    int score = 0;

                    System.out.println("\n==============================");
                    System.out.println("       STARTING QUIZ");
                    System.out.println("==============================");

                    for (Question q : quiz) {

                        System.out.println("\n" + q.question);

                        for (String option : q.options) {
                            System.out.println(option);
                        }

                        String answer;

                        while (true) {

                            System.out.print("Enter your answer: ");
                            answer = sc.nextLine().toUpperCase().trim();

                            if (answer.equals("A") ||
                                    answer.equals("B") ||
                                    answer.equals("C") ||
                                    answer.equals("D")) {
                                break;
                            }

                            System.out.println(
                                    "Invalid input! Enter A, B, C or D."
                            );
                        }

                        if (answer.equalsIgnoreCase(q.correctAnswer)) {

                            System.out.println("Correct!");
                            score++;

                        } else {

                            System.out.println("Wrong!");
                            System.out.println(
                                    "Correct Answer: " + q.correctAnswer
                            );
                        }
                    }

                    System.out.println("\n==============================");
                    System.out.println("       QUIZ COMPLETED!");
                    System.out.println("==============================");

                    System.out.println("Name: " + name);
                    System.out.println("Score: " + score + "/" + quiz.length);

                    double percentage =
                            ((double) score / quiz.length) * 100;

                    int wrongAnswers = quiz.length - score;

                    System.out.printf(
                            "Percentage: %.2f%%\n",
                            percentage
                    );

                    System.out.println("Correct Answers: " + score);
                    System.out.println("Wrong Answers: " + wrongAnswers);
                    System.out.println("Total Questions: " + quiz.length);

                    String result;

                    if (score >= 4) {

                        result = "PASS";
                        System.out.println("Result: PASS");

                    } else {

                        result = "FAIL";
                        System.out.println("Result: FAIL");
                    }

                    ScoreManager.saveScore(
                            name,
                            score,
                            quiz.length,
                            percentage,
                            result
                    );

                    ScoreManager.showPreviousScores();
                    ScoreManager.showHighestScore();

                    System.out.print("\nPlay again? (Y/N): ");
                    playAgain = sc.nextLine().trim();

                    while (!playAgain.equalsIgnoreCase("Y") &&
                            !playAgain.equalsIgnoreCase("N")) {

                        System.out.print(
                                "Invalid choice! Enter Y or N: "
                        );

                        playAgain = sc.nextLine().trim();
                    }
                }

            } else if (choice.equals("2")) {

                ScoreManager.showPreviousScores();

            } else if (choice.equals("3")) {

                ScoreManager.showHighestScore();

            } else if (choice.equals("4")) {

                System.out.println(
                        "\nThank you for playing the Java Quiz App!"
                );
                break;

            } else {

                System.out.println(
                        "\nInvalid choice! Please select 1, 2, 3 or 4."
                );
            }
        }

        sc.close();
    }
}