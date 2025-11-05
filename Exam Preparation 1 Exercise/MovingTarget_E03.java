import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class MovingTarget_E03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<Integer> targets = Arrays.stream(scanner.nextLine().split(" "))
                .map(Integer::parseInt).collect(Collectors.toList());

        String command = scanner.nextLine();

        while (!command.equals("End")) {
            String[] commandParts = command.split(" ");
            String commandName = commandParts[0];
            int position = Integer.parseInt(commandParts[1]);

            switch (commandName) {
                case "Shoot" -> {
                    int power = Integer.parseInt(commandParts[2]);

                    if (position >= 0 && position <= targets.size() - 1) {

                        int shotTarget = targets.get(position);
                        shotTarget -= power;

                        if (shotTarget <= 0) {
                            targets.remove(position);
                        } else {
                            targets.set(position, shotTarget);
                        }
                    }
                }
                case "Add" -> {
                    int value = Integer.parseInt(commandParts[2]);
                    if (position >= 0 && position <= targets.size() - 1) {
                        targets.add(position, value);
                    } else {
                        System.out.println("Invalid placement!");
                    }
                }
                case "Strike" -> {
                    int radius = Integer.parseInt(commandParts[2]);

                    if (position - radius >= 0 && position + radius <= targets.size() - 1) {
                        targets.subList(position - radius, position + radius + 1).clear();
                    } else {
                        System.out.println("Strike missed!");
                    }
                }
            }
            command = scanner.nextLine();
        }
        System.out.println(targets.toString()
                .replace("[", "")
                .replace("]", "")
                .replaceAll(", ", "|"));
    }
}
