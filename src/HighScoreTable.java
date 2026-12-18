import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.FileNotFoundException;

public class HighScoreTable {
    private static final String highScores = "highscores.txt";
    private ArrayList<ScoreEntry> entries = new ArrayList<>();

    public HighScoreTable() {
        load();
    }



    public void load() {
        File file = new File(highScores);
        if (!file.exists()) {
            return;
        }
        try {
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(",");
                if (parts.length != 3) {
                    continue;
                }
                try {
                    int matches = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    double score = Double.parseDouble(parts[2].trim());
                    entries.add(new ScoreEntry(matches, name, score));
                } catch (NumberFormatException n) {
                    continue;
                }
                }

                }catch (FileNotFoundException e) {
            System.out.println("Could not load high score");

            }
        }



    public void save() {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter(highScores));
            for (ScoreEntry entry : entries) {
                writer.println(entry.getMatchesRequired() + "," + entry.getPlayerName() + "," + entry.getScore());
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Could not save high score");
        }

    }

    public void display() {
        Collections.sort(entries);
        System.out.println("High Scores:");
        System.out.printf("%-20s %-10s %-10s%n", "Player Name", "Matches", "Score");

        for (int i = 2; i <= 4; i++) {
            System.out.printf("%-20s %-10s %-10s%n", "--------------------", "----------", "----------");
            System.out.println("---  " + i + " matches ---");
            int shown = 0;

            for (ScoreEntry entry : entries) {
                if (entry.getMatchesRequired() == i && shown < 5) {
                    System.out.printf("%-20s %-10d %-10.1f%n", entry.getPlayerName(), entry.getMatchesRequired(), entry.getScore());
                    shown++;
                }
            }
            if (shown == 0) {
                System.out.printf("%-20s %-10s %-10s%n", "No scores available", "----------", "----------");
            }

        }


    }

    public void addResult(GameResult result) {
        ScoreEntry entry = new ScoreEntry(result.getMatchesRequired(),
                result.getPlayerName(), result.calculateScore());
        entries.add(entry);


    }

    public ArrayList<ScoreEntry> getEntries() {
        return entries;
    }
}
