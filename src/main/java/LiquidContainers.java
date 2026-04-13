
import java.util.Scanner;

public class LiquidContainers {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int first = 0;
        int second = 0;
        int limite = 100;

        while (true) {

            System.out.println("First: " + first + "/100");
            System.out.println("Second: " + second + "/100");
            String input = scan.nextLine();

            if (input.equals("quit")) {
                break;
            }

            String[] parts = input.split(" ");

            if (parts.length < 2) {
                System.out.println("Entrada invalida");
                continue;
            }

            String comando = parts[0];
            int amount = Integer.valueOf(parts[1]);

            if (amount <= 0) {
                continue;
            }

            if (comando.equals("add")) {
                if (amount + first > limite) {
                    first = 100;
                } else {
                    first += amount;
                }
            } else if (comando.equals("move")) {
                if (amount > first) {
                    amount = first;
                }

                first -= amount;
                second += amount;

                if (second > 100) {
                    second = 100;
                }
            } else if (comando.equals("remove")) {
                if (second - amount <= 0) {
                    second = 0;
                } else {
                    second -= amount;
                }
            }
        }
    }
}
