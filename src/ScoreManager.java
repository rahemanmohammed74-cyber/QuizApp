import java.io.FileWriter;
import java.io.IOException;

public class ScoreManager {

    public static void saveScore(String name, int score) {

        try {

            FileWriter writer =
                    new FileWriter("scores.txt", true);

            writer.write(name + " : " + score + "\n");

            writer.close();

            System.out.println("Score saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving score.");
        }
    }
}
