import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;

public class SnakesAndLadders {

    static final int BOARD_SIZE = 100;

    // Snakes: head -> tail
    static final Map<Integer, Integer> SNAKES = new HashMap<>();
    // Ladders: base -> top
    static final Map<Integer, Integer> LADDERS = new HashMap<>();

    static {
        SNAKES.put(16, 6);
        SNAKES.put(47, 26);
        SNAKES.put(49, 11);
        SNAKES.put(56, 53);
        SNAKES.put(62, 19);
        SNAKES.put(64, 60);
        SNAKES.put(87, 24);
        SNAKES.put(93, 73);
        SNAKES.put(95, 75);
        SNAKES.put(99, 78);

        LADDERS.put(1, 38);
        LADDERS.put(4, 14);
        LADDERS.put(9, 31);
        LADDERS.put(20, 38);
        LADDERS.put(28, 84);
        LADDERS.put(40, 59);
        LADDERS.put(51, 67);
        LADDERS.put(63, 81);
        LADDERS.put(71, 91);
    }

    static int rollDie(Random rand) {
        return 1 + rand.nextInt(6);
    }

    /**
     * Applies movement from current position by a die roll.
     * Returns the final square after applying snakes/ladders.
     * If the roll would overshoot 100, the player bounces back.
     */
    static int applyMove(int position, int roll) {
        int next = position + roll;
        if (next > BOARD_SIZE) {
            // bounce back
            next = BOARD_SIZE - (next - BOARD_SIZE);
        }
        if (SNAKES.containsKey(next)) {
            return SNAKES.get(next);
        }
        if (LADDERS.containsKey(next)) {
            return LADDERS.get(next);
        }
        return next;
    }

    static boolean isWinner(int position) {
        return position == BOARD_SIZE;
    }

    static void printBoard(int[] positions, String[] names) {
        // Print 10x10 board, rows alternate direction (snake pattern)
        // Row 10 (squares 100-91) at top, row 1 (squares 1-10) at bottom
        System.out.println();
        for (int row = 9; row >= 0; row--) {
            System.out.print("+----".repeat(10) + "+\n|");
            for (int col = 0; col < 10; col++) {
                int sq;
                if (row % 2 == 0) {
                    sq = row * 10 + col + 1;
                } else {
                    sq = row * 10 + (9 - col) + 1;
                }
                String cell = buildCell(sq, positions, names);
                System.out.printf("%4s|", cell);
            }
            System.out.println();
        }
        System.out.println("+----".repeat(10) + "+");
        System.out.println();
    }

    private static String buildCell(int sq, int[] positions, String[] names) {
        // Mark snakes with S, ladders with L, players with their index
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < positions.length; i++) {
            if (positions[i] == sq) {
                sb.append((char) ('1' + i));
            }
        }
        if (SNAKES.containsKey(sq)) {
            sb.append('S');
        } else if (LADDERS.containsKey(sq)) {
            sb.append('L');
        }
        if (sb.length() == 0) {
            return Integer.toString(sq);
        }
        // Show square number shortened if needed
        if (sb.length() >= 4) return sb.substring(0, 4);
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println("=== Snakes and Ladders ===");
        Scanner scanner = new Scanner(System.in);

        System.out.print("Number of players (2-4): ");
        int numPlayers = 2;
        try {
            numPlayers = Integer.parseInt(scanner.nextLine().trim());
            if (numPlayers < 2 || numPlayers > 4) {
                System.out.println("Defaulting to 2 players.");
                numPlayers = 2;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Defaulting to 2 players.");
        }

        String[] names = new String[numPlayers];
        for (int i = 0; i < numPlayers; i++) {
            System.out.print("Enter name for Player " + (i + 1) + ": ");
            String name = scanner.nextLine().trim();
            names[i] = name.isEmpty() ? "Player " + (i + 1) : name;
        }

        runGame(scanner, names);
    }

    static void runGame(Scanner scanner, String[] names) {
        int numPlayers = names.length;
        int[] positions = new int[numPlayers]; // all start at 0 (off-board)
        Random rand = new Random();

        printBoard(positions, names);
        printLegend();

        int current = 0;
        while (true) {
            System.out.print(names[current] + "'s turn — press Enter to roll (Q to quit): ");
            String input = scanner.nextLine();
            if (input != null && input.trim().equalsIgnoreCase("Q")) {
                System.out.println("Game quit. Goodbye!");
                return;
            }

            int roll = rollDie(rand);
            int oldPos = positions[current];
            int rawNext = oldPos + roll;
            int newPos = applyMove(oldPos, roll);
            positions[current] = newPos;

            System.out.printf("%s rolled a %d: %s -> %d%n", names[current], roll,
                    oldPos == 0 ? "start" : String.valueOf(oldPos), rawNext > BOARD_SIZE ? BOARD_SIZE : rawNext);

            if (rawNext > BOARD_SIZE) {
                System.out.printf("  Overshot! Bounced back to %d.%n", newPos);
            } else if (SNAKES.containsKey(rawNext)) {
                System.out.printf("  SNAKE! Slid down from %d to %d!%n", rawNext, newPos);
            } else if (LADDERS.containsKey(rawNext)) {
                System.out.printf("  LADDER! Climbed up from %d to %d!%n", rawNext, newPos);
            }

            if (isWinner(newPos)) {
                printBoard(positions, names);
                System.out.println("*** " + names[current] + " wins! Congratulations! ***");
                return;
            }

            printBoard(positions, names);
            current = (current + 1) % numPlayers;
        }
    }

    private static void printLegend() {
        System.out.println("Legend: S=Snake head  L=Ladder base  1/2/3/4=Player positions");
        System.out.println("Snakes: 16->6, 47->26, 49->11, 56->53, 62->19, 64->60, 87->24, 93->73, 95->75, 99->78");
        System.out.println("Ladders: 1->38, 4->14, 9->31, 20->38, 28->84, 40->59, 51->67, 63->81, 71->91");
        System.out.println();
    }
}
