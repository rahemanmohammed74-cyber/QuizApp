import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ScoreManager {

    // Save the quiz score to scores.txt
    public static void saveScore(
            String name,
            int score,
            int totalQuestions,
            double percentage,
            String result) {

        try (FileWriter writer = new FileWriter("scores.txt", true)) {

            writer.write("Name: " + name + "\n");
            writer.write("Score: " + score + "/" + totalQuestions + "\n");
            writer.write(String.format("Percentage: %.2f%%\n", percentage));
            writer.write("Result: " + result + "\n");
            writer.write("--------------------------------\n");

            System.out.println("Score saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving score.");
        }
    }

    // Show all previous quiz scores
    public static void showPreviousScores() {

        try (BufferedReader reader =
                     new BufferedReader(new FileReader("scores.txt"))) {

            String line;
            boolean hasScores = false;

            System.out.println("\n================================");
            System.out.println("       PREVIOUS QUIZ SCORES");
            System.out.println("================================");

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                hasScores = true;
            }

            if (!hasScores) {
                System.out.println("No previous scores found.");
            }

            System.out.println("================================");

        } catch (IOException e) {
            System.out.println("No previous scores found.");
        }
    }

    // Show the highest score
    public static void showHighestScore() {

        try (BufferedReader reader =
                     new BufferedReader(new FileReader("scores.txt"))) {

            String line;

            String highestName = "";
            int highestScore = -1;
            int highestTotal = 0;
            double highestPercentage = 0;

            while ((line = reader.readLine()) != null) {

                if (line.startsWith("Name: ")) {

                    String name = line.substring(6);

                    String scoreLine = reader.readLine();

                    if (scoreLine != null && scoreLine.startsWith("Score: ")) {

                        String scoreText = scoreLine.substring(7);

                        String[] parts = scoreText.split("/");

                        int score = Integer.parseInt(parts[0]);
                        int total = Integer.parseInt(parts[1]);

                        String percentageLine = reader.readLine();

                        if (percentageLine != null &&
                                percentageLine.startsWith("Percentage: ")) {

                            String percentageText =
                                    percentageLine.substring(12)
                                            .replace("%", "");

                            double percentage =
                                    Double.parseDouble(percentageText);

                            if (score > highestScore) {

                                highestScore = score;
                                highestName = name;
                                highestTotal = total;
                                highestPercentage = percentage;
                            }
                        }
                    }
                }
            }

            System.out.println("\n================================");
            System.out.println("          HIGHEST SCORE");
            System.out.println("================================");

            if (highestScore == -1) {

                System.out.println("No scores found.");

            } else {

                System.out.println("Name: " + highestName);
                System.out.println(
                        "Score: " + highestScore + "/" + highestTotal
                );

                System.out.printf(
                        "Percentage: %.2f%%\n",
                        highestPercentage
                );
            }

            System.out.println("================================");

        } catch (IOException | NumberFormatException e) {

            System.out.println("Unable to read highest score.");
        }
    }
}