import java.util.Random;

public class SnakeAndLadder {

    static int win = 100;
    static Random rand = new Random();

    static int dice() {
        return rand.nextInt(6) + 1;
    }

    static int option() {
        return rand.nextInt(3);
    }

    static int move(int pos, int dice, int choice) {

        if (choice == 1) {
            pos = pos + dice;
        } else if (choice == 2) {
            pos = pos - dice;
        }

        if (pos < 0) {
            pos = 0;
        }

        if (pos > win) {
            pos = pos - dice;
        }

        return pos;
    }

    public static void main(String[] args) {

        int p1 = 0;
        int p2 = 0;
        int count = 0;
        boolean p1Turn = true;

        while (p1 != win && p2 != win) {

            int diceValue = dice();
            int choice = option();
            count++;

            if (p1Turn) {
                p1 = move(p1, diceValue, choice);
                System.out.println("Player 1 position: " + p1);
                if (choice != 1) {
                    p1Turn = false;
                }
            } else {
                p2 = move(p2, diceValue, choice);
                System.out.println("Player 2 position: " + p2);
                if (choice != 1) {
                    p1Turn = true;
                }
            }
        }

        if (p1 == win) {
            System.out.println("Player 1 wins");
        } else {
            System.out.println("Player 2 wins");
        }

        System.out.println("Total dice rolls: " + count);
    }
}
