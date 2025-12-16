import java.util.Random;

public class SnakeAndLadder {

    static final int NO_PLAY = 0;
    static final int LADDER = 1;
    static final int SNAKE = 2;
    static final int WINNING_POSITION = 100;

    public static void playWithTwoPlayers() {

        int player1Position = 0;
        int player2Position = 0;
        int currentPlayer = 1;

        Random random = new Random();

        while (player1Position < WINNING_POSITION &&
                player2Position < WINNING_POSITION) {

            int dice = random.nextInt(6) + 1;
            int option = random.nextInt(3);

            System.out.println("Player " + currentPlayer +
                    " rolled dice: " + dice);

            if (currentPlayer == 1) {
                player1Position = movePlayer(player1Position, dice, option);
                System.out.println("Player 1 Position: " + player1Position);
            } else {
                player2Position = movePlayer(player2Position, dice, option);
                System.out.println("Player 2 Position: " + player2Position);
            }

            // Switch turn only if NOT ladder
            if (option != LADDER) {
                currentPlayer = (currentPlayer == 1) ? 2 : 1;
            }

            System.out.println("--------------------------------");
        }

        if (player1Position == WINNING_POSITION)
            System.out.println("Player 1 Wins the Game!");
        else
            System.out.println("Player 2 Wins the Game!");
    }

    private static int movePlayer(int position, int dice, int option) {

        switch (option) {
            case LADDER:
                if (position + dice <= WINNING_POSITION)
                    position += dice;
                System.out.println("Ladder!");
                break;

            case SNAKE:
                position -= dice;
                System.out.println("Snake!");
                break;

            default:
                System.out.println("No Play!");
        }

        if (position < 0)
            position = 0;

        return position;
    }
}
