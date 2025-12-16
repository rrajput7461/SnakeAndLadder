import java.util.Random;

public class SnakeAndLadder {

    static final int NO_PLAY = 0;
    static final int LADDER = 1;
    static final int SNAKE = 2;
    static final int WINNING_POSITION = 100;

    public static void playTillExactWin() {

        int position = 0;
        Random random = new Random();

        while (position != WINNING_POSITION) {

            int dice = random.nextInt(6) + 1;
            int option = random.nextInt(3);

            int previousPosition = position;

            switch (option) {
                case LADDER:
                    position += dice;
                    break;

                case SNAKE:
                    position -= dice;
                    break;

                default:
                    // NO_PLAY: position unchanged
                    break;
            }

            // If position goes below 0, reset to 0
            if (position < 0) {
                position = 0;
            }

            // If position exceeds 100, stay at previous position
            if (position > WINNING_POSITION) {
                position = previousPosition;
            }
        }

        System.out.println("Player reached exact position " + WINNING_POSITION);
    }
}
