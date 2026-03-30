public class SnakesAndLaddersTest {

    public static void main(String[] args) {
        int failures = 0;
        failures += testApplyMoveNormal();
        failures += testApplyMoveSnake();
        failures += testApplyMoveLadder();
        failures += testApplyMoveOvershoot();
        failures += testApplyMoveExactWin();
        failures += testIsWinner();
        failures += testRollDieRange();

        if (failures == 0) {
            System.out.println("All tests passed.");
            System.exit(0);
        } else {
            System.out.println("Tests finished with failures: " + failures);
            System.exit(1);
        }
    }

    private static int testApplyMoveNormal() {
        int failures = 0;
        System.out.println("Running applyMove normal tests:");

        // No snake or ladder
        failures += assertEquals("move from 5 roll 3 -> 8", 8, SnakesAndLadders.applyMove(5, 3));
        failures += assertEquals("move from 0 roll 5 -> 5", 5, SnakesAndLadders.applyMove(0, 5));
        failures += assertEquals("move from 50 roll 2 -> 52", 52, SnakesAndLadders.applyMove(50, 2));

        System.out.println("applyMove normal tests. Failures: " + failures);
        return failures;
    }

    private static int testApplyMoveSnake() {
        int failures = 0;
        System.out.println("Running applyMove snake tests:");

        // 16 -> 6
        failures += assertEquals("land on snake head 16 -> 6", 6, SnakesAndLadders.applyMove(10, 6));
        // 99 -> 78
        failures += assertEquals("land on snake head 99 -> 78", 78, SnakesAndLadders.applyMove(93, 6));
        // 62 -> 19
        failures += assertEquals("land on snake head 62 -> 19", 19, SnakesAndLadders.applyMove(56, 6));
        // 47 -> 26
        failures += assertEquals("land on snake head 47 -> 26", 26, SnakesAndLadders.applyMove(41, 6));

        System.out.println("applyMove snake tests. Failures: " + failures);
        return failures;
    }

    private static int testApplyMoveLadder() {
        int failures = 0;
        System.out.println("Running applyMove ladder tests:");

        // 1 -> 38
        failures += assertEquals("land on ladder 1 -> 38", 38, SnakesAndLadders.applyMove(0, 1));
        // 28 -> 84
        failures += assertEquals("land on ladder 28 -> 84", 84, SnakesAndLadders.applyMove(22, 6));
        // 4 -> 14
        failures += assertEquals("land on ladder 4 -> 14", 14, SnakesAndLadders.applyMove(0, 4));
        // 9 -> 31
        failures += assertEquals("land on ladder 9 -> 31", 31, SnakesAndLadders.applyMove(3, 6));

        System.out.println("applyMove ladder tests. Failures: " + failures);
        return failures;
    }

    private static int testApplyMoveOvershoot() {
        int failures = 0;
        System.out.println("Running applyMove overshoot tests:");

        // At 98, roll 6 -> would be 104 -> bounce to 96
        failures += assertEquals("overshoot 98+6=104 -> bounce to 96", 96, SnakesAndLadders.applyMove(98, 6));
        // At 97, roll 5 -> 102 -> bounce to 98
        failures += assertEquals("overshoot 97+5=102 -> bounce to 98", 98, SnakesAndLadders.applyMove(97, 5));
        // At 99, roll 2 -> 101 -> bounce to 99 (snake head -> 78)
        failures += assertEquals("overshoot 99+2=101 -> bounce to 99 -> snake to 78", 78, SnakesAndLadders.applyMove(99, 2));

        System.out.println("applyMove overshoot tests. Failures: " + failures);
        return failures;
    }

    private static int testApplyMoveExactWin() {
        int failures = 0;
        System.out.println("Running applyMove exact win tests:");

        failures += assertEquals("exact roll to 100", 100, SnakesAndLadders.applyMove(94, 6));
        failures += assertEquals("exact roll to 100 from 97 roll 3", 100, SnakesAndLadders.applyMove(97, 3));

        System.out.println("applyMove exact win tests. Failures: " + failures);
        return failures;
    }

    private static int testIsWinner() {
        int failures = 0;
        System.out.println("Running isWinner tests:");

        failures += assertBool("isWinner at 100", true, SnakesAndLadders.isWinner(100));
        failures += assertBool("isWinner at 99", false, SnakesAndLadders.isWinner(99));
        failures += assertBool("isWinner at 0", false, SnakesAndLadders.isWinner(0));

        System.out.println("isWinner tests. Failures: " + failures);
        return failures;
    }

    private static int testRollDieRange() {
        int failures = 0;
        System.out.println("Running rollDie range tests:");

        java.util.Random rand = new java.util.Random(42);
        boolean[] seen = new boolean[7]; // index 1-6
        for (int i = 0; i < 1000; i++) {
            int roll = SnakesAndLadders.rollDie(rand);
            if (roll < 1 || roll > 6) {
                System.out.println("[FAIL] rollDie out of range: " + roll);
                failures++;
                break;
            }
            seen[roll] = true;
        }
        for (int v = 1; v <= 6; v++) {
            if (!seen[v]) {
                System.out.println("[FAIL] rollDie never produced value: " + v);
                failures++;
            }
        }

        System.out.println("rollDie range tests. Failures: " + failures);
        return failures;
    }

    private static int assertEquals(String testName, int expected, int actual) {
        if (expected == actual) return 0;
        System.out.println("[FAIL] " + testName + "\n  expected: " + expected + "\n  actual:   " + actual);
        return 1;
    }

    private static int assertBool(String testName, boolean expected, boolean actual) {
        if (expected == actual) return 0;
        System.out.println("[FAIL] " + testName + "\n  expected: " + expected + "\n  actual:   " + actual);
        return 1;
    }
}
