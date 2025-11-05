import java.util.Scanner;

public class ComputerStore_E01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double totalPrice = 0;
        double totalTaxes = 0;
        double totalPriceWithoutTaxes = 0;

        String input = scanner.nextLine();
        while (!input.equals("special") && !input.equals("regular")) {

            double currentPrice = Double.parseDouble(input);

            if (currentPrice < 0) {
                System.out.println("Invalid price!");
                input = scanner.nextLine();
                continue;
            }
            totalPriceWithoutTaxes += currentPrice;

            double tax = currentPrice * 0.20;
            totalTaxes += tax;
            currentPrice += tax;

            totalPrice += currentPrice;

            input = scanner.nextLine();
        }
        if (input.equals("special")) {
            totalPrice = totalPrice - 0.10 * totalPrice;
            //totalPrice = 0.9 * totalPrice;
            //totalPrice *= 0.9;
        }
        if (totalPrice <= 0) {
            System.out.println("Invalid order!");
        } else {
            System.out.println("Congratulations you've just bought a new computer!");
            System.out.printf("Price without taxes: %.2f$%n", totalPriceWithoutTaxes);
            System.out.printf("Taxes: %.2f$%n", totalTaxes);
            System.out.println("-----------");
            System.out.printf("Total price: %.2f$", totalPrice);

        }
    }
}
