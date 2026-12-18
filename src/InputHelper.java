import java.util.Scanner;

public class InputHelper {
    private static final Scanner scanner = new Scanner(System.in);




    public static String readName(String prompt) {
        System.out.print(prompt);
        String name = scanner.nextLine().trim();
        if (name.isEmpty() || name.contains(",")) {
            System.out.println("Invalid name. Please enter a valid name without commas.");
            return readName(prompt);
        }
        return name;
    }

    public static int readRank(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            int rankIndex = rankIndexFromInput(input);
            if (rankIndex != -1) {
                return rankIndex;
            }
            System.out.println("Invalid rank. Please enter a valid rank (2-10, Jack, Queen, King, Ace).");
        }
    }

    public static int readIntInRange(String prompt, int min, int max){

        while (true) {
            System.out.print(prompt);
                String line = scanner.nextLine().trim();
                try {
                    int value = Integer.parseInt(line);
                    if (value >= min && value <= max) {
                        return value;
                    }
                    System.out.println("Please enter a number between " + min + " and " + max + ".");
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a valid integer.");
                }


        }


    }

    public static int rankIndexFromInput(String input) {

        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10",
                "Jack", "Queen", "King", "Ace"};

        for (int i = 0; i < 13; i++) {
            if (ranks[i].equalsIgnoreCase(input.trim())) {
                return i;
            }
            if ( i >=9 && input.trim().equalsIgnoreCase(ranks[i].substring(0, 1).toUpperCase())) {
                return i;
            }
        }
        return -1;

    }

    public static boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim().toLowerCase();
            if (line.equalsIgnoreCase("y") || line.equalsIgnoreCase("yes")) {
                return true;
            } else if (line.equalsIgnoreCase("n") || line.equalsIgnoreCase("no")) {
                return false;
            } else {
                System.out.println("Invalid input. Please enter 'y' or 'n'.");
            }
        }
    }
}