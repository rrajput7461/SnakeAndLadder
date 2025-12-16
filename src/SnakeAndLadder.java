import java.util.Random;

public class SnakeAndLadder {

    public static void rollDie() {
        Random random = new Random();
        int dice = random.nextInt(6) + 1;
        System.out.println("Dice rolled: " + dice);
    }
}
