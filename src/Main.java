import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String item;
        double price;
        int quantity;
        char currency = '$';
        double total;

        System.out.print("What item would you like to buy? ");
        item = scanner.nextLine();
        // item = scanner.next(); input: Chicken Wings output: Chicken

        System.out.print("What is the price per item? ");
        price = scanner.nextDouble();

        System.out.print("How many would you like to buy? ");
        quantity = scanner.nextInt();

        total = price * quantity;

        if (quantity == 1) {
            System.out.println("\nYou bought 1 " + item + ".");
        } else {
            System.out.println("\nYou bought " + quantity + " " + item + "s.");
        }

        System.out.printf("Your total is: %c%.2f%n", currency, total);

        scanner.close();
    }
}