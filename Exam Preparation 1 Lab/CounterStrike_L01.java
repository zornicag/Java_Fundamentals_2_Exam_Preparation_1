import java.util.Scanner;

public class CounterStrike_L01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int initialEnergy = Integer.parseInt(scanner.nextLine());

        int countBattleWon = 0;

        String input = scanner.nextLine();
        while (!input.equals("End of battle")) {

            int distanceToEnemy = Integer.parseInt(input);

            if (initialEnergy >= distanceToEnemy) {

                initialEnergy -= distanceToEnemy;

                countBattleWon++;
            } else {
                System.out.printf("Not enough energy! " +
                                "Game ends with %d won battles and %d energy",
                        countBattleWon, initialEnergy);
                return;
            }
            if (countBattleWon % 3 == 0) {
                initialEnergy += countBattleWon;
            }

            input = scanner.nextLine();
        }
        System.out.printf("Won battles: %d. Energy left: %d", countBattleWon, initialEnergy);
    }
}
