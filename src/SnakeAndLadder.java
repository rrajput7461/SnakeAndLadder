import java.util.Random;

public class SnakeAndLadder {

    static final int NO_PLAY = 0;
    static final int LADDER = 1;
    static final int SNAKE = 2;

    public static void playerOption() {

        int position = 0;
        Random random = new Random();

        int dice = random.nextInt(6) + 1;
        int option = random.nextInt(3);

        switch (option) {
            case LADDER:
                position += dice;
                System.out.println("Ladder! Move ahead by " + dice);
                break;

            case SNAKE:
                position -= dice;
                System.out.println("Snake! Move back by " + dice);
                break;

            default:
                System.out.println("No Play! Stay at same position");
        }

        if (position < 0) {
            position = 0;
        }

        System.out.println("Current Position: " + position);
    }
}
