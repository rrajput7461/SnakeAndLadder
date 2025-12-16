import java.util.Random;

public class SnakeAndLadder {

    static final int NO_PLAY = 0;
    static final int LADDER = 1;
    static final int SNAKE = 2;
    static final int WINNING_POSITION = 100;

    public static void playTillWin() {

        int position = 0;
        Random random = new Random();

        while (position < WINNING_POSITION) {

            int dice = random.nextInt(6) + 1;
            int option = random.nextInt(3);

            switch (option) {
                case LADDER:
                    position += dice;
                    break;

                case SNAKE:
                    position -= dice;
                    break;

                default:
                    // NO_PLAY → position unchanged
                    break;
            }

            if (position < 0) {
                position = 0;
            }
        }

        System.out.println("Player reached position " + WINNING_POSITION);
    }
}
