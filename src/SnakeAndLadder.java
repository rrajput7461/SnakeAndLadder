import java.util.Random;

public class SnakeAndLadder {

    static final int NO_PLAY = 0;
    static final int LADDER = 1;
    static final int SNAKE = 2;
    static final int WINNING_POSITION = 100;

    public static void playAndCountDice() {

        int position = 0;
        int diceCount = 0;
        Random random = new Random();

        while (position < WINNING_POSITION) {

            int dice = random.nextInt(6) + 1;
            diceCount++;

            int option = random.nextInt(3);

            switch (option) {
                case LADDER:
                    position += dice;
                    System.out.println("Ladder! Dice: " + dice);
                    break;

                case SNAKE:
                    position -= dice;
                    System.out.println("Snake! Dice: " + dice);
                    break;

                default:
                    System.out.println("No Play! Dice: " + dice);
            }

            if (position < 0) {
                position = 0;
            }

            System.out.println("Dice Count: " + diceCount +
                    " | Current Position: " + position);
            System.out.println("--------------------------------");
        }

        System.out.println("Player won the game!");
        System.out.println("Total Dice Rolls: " + diceCount);
    }
}
