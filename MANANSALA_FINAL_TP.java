/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays;

public class Main
{
	public static void main(String[] args) {
		   Scanner input = new Scanner(System.in);

        // menu items (drinks, desserts, specials, shakes)
        String[] items = { 
            "Espresso", "Latte", "Cappuccino", "Mocha", "Iced Americano",
            "Matcha Latte", "Caramel Macchiato", "Vanilla Cold Brew", "Hazelnut Mocha", "Chai Tea Latte",
            "Chocolate Chip Cookie", "Blueberry Muffin", "Cheesecake Slice", "Croissant", "Banana Bread",
            "Cinnamon Roll", "Oatmeal Raisin Cookie", "Chocolate Lava Cake", "Macaron Box", "Tiramisu Cup",
            "Peppermint Mocha", "Gingerbread Latte", "Holiday Hot Cocoa", "Red Velvet Cupcake", "Snowflake Sugar Cookie",
            "Strawberry Shake", "Chocolate Shake", "Mango Shake", "Cookies & Cream Shake", "Avocado Shake"
        };

        // prices aligned with items
        double[] prices = { 
            80.0, 120.0, 110.0, 130.0, 100.0,
            140.0, 135.0, 125.0, 145.0, 115.0,
            45.0, 60.0, 95.0, 55.0, 50.0,
            70.0, 48.0, 110.0, 150.0, 105.0,
            150.0, 145.0, 130.0, 95.0, 60.0,
            120.0, 125.0, 115.0, 135.0, 140.0
        };

        // arrays for orders
        ArrayList<String> orderedItems = new ArrayList<>();
        ArrayList<Integer> quantities = new ArrayList<>();
        ArrayList<Double> totals = new ArrayList<>();
        ArrayList<String> notes = new ArrayList<>();

        System.out.println("Welcome to J.Felix Café!");

        // input name and mood
        System.out.print("Enter your name: ");
        String name = input.nextLine().trim();

        System.out.print("How are you feeling today? (happy/sad/tired/stressed/festive): ");
        String mood = input.nextLine().trim().toLowerCase();

        // mood suggestions
        switch (mood) {
            case "happy": System.out.println("Mood Match: Macaron Box or Matcha Latte."); break;
            case "sad": System.out.println("Mood Match: Chocolate Lava Cake or Mocha."); break;
            case "tired": System.out.println("Mood Match: Espresso, Iced Americano, or Mango Shake."); break;
            case "stressed": System.out.println("Mood Match: Chai Tea Latte or Cheesecake Slice."); break;
            case "festive": System.out.println("Mood Match: Peppermint Mocha or Red Velvet Cupcake."); break;
            default: System.out.println("Choose anything you like!");
        }

        boolean stillOrdering = true;

        while (stillOrdering) {
            // menu display
            System.out.println("\nMENU");

            System.out.println("DRINKS");
            for (int i = 0; i < 10; i++) {
                System.out.printf("%2d. %-25s ₱%.2f%n", i + 1, items[i], prices[i]);
            }

            System.out.println("\nDESSERTS");
            for (int i = 10; i < 20; i++) {
                System.out.printf("%2d. %-25s ₱%.2f%n", i + 1, items[i], prices[i]);
            }

            System.out.println("\nSEASONAL SPECIALS");
            for (int i = 20; i < 25; i++) {
                System.out.printf("%2d. %-25s ₱%.2f%n", i + 1, items[i], prices[i]);
            }

            System.out.println("\nSHAKES");
            for (int i = 25; i < items.length; i++) {
                System.out.printf("%2d. %-25s ₱%.2f%n", i + 1, items[i], prices[i]);
            }

            // order input
            System.out.print("\nChoose an item (1–30): ");
            int choice = input.nextInt();
            if (choice < 1 || choice > items.length) {
                System.out.println("Invalid choice. Try again.");
                continue;
            }

            System.out.print("Enter quantity: ");
            int quantity = input.nextInt();
            input.nextLine();

            System.out.print("Any notes for this order? ");
            String note = input.nextLine().trim();

            // subtotal, discount, total
            double subtotal = prices[choice - 1] * quantity;
            double discount = (quantity >= 3) ? 0.10 * subtotal : 0.0;
            double total = subtotal - discount;

            // add to arrays
            orderedItems.add(items[choice - 1]);
            quantities.add(quantity);
            totals.add(total);
            notes.add(note);

            // receipt update
            System.out.println("\nUPDATED RECEIPT");
            double grandTotal = 0.0;
            for (int i = 0; i < orderedItems.size(); i++) {
                System.out.printf("%d. %-25s x%d  ₱%.2f%n", i + 1, orderedItems.get(i), quantities.get(i), totals.get(i));
                if (!notes.get(i).isEmpty()) {
                    System.out.println("   Note: " + notes.get(i));
                }
                grandTotal += totals.get(i);
            }
            System.out.printf("TOTAL: ₱%.2f%n", grandTotal);

            // remove option
            System.out.print("\nDo you want to remove any item? (yes/no): ");
            String removeResponse = input.nextLine().trim().toLowerCase();

            if (removeResponse.equals("yes")) {
                if (orderedItems.isEmpty()) {
                    System.out.println("No items to remove.");
                } else {
                    System.out.println("\nCurrent Orders:");
                    for (int i = 0; i < orderedItems.size(); i++) {
                        System.out.printf("%d. %-25s x%d  ₱%.2f%n", i + 1, orderedItems.get(i), quantities.get(i), totals.get(i));
                    }

                    System.out.print("Enter the number of the item to remove: ");
                    int removeIndex = input.nextInt();
                    input.nextLine();

                    if (removeIndex >= 1 && removeIndex <= orderedItems.size()) {
                        int actualIndex = removeIndex - 1;
                        System.out.println("Removed: " + orderedItems.get(actualIndex));
                        orderedItems.remove(actualIndex);
                        quantities.remove(actualIndex);
                        totals.remove(actualIndex);
                        notes.remove(actualIndex);
                    } else {
                        System.out.println("Invalid number. No item removed.");
                    }
                }
            }

            // continue ordering
            System.out.print("\nWould you like to order another item? (yes/no): ");
            String response = input.nextLine().trim().toLowerCase();
            stillOrdering = response.equals("yes");
        }

        // final receipt
        System.out.println("\nFINAL RECEIPT");
        double finalTotal = 0.0;
        for (int i = 0; i < orderedItems.size(); i++) {
            System.out.printf("%-25s x%d  ₱%.2f%n", orderedItems.get(i), quantities.get(i), totals.get(i));
            if (!notes.get(i).isEmpty()) {
                System.out.println("   Note: " + notes.get(i));
            }
            finalTotal += totals.get(i);
        }
        System.out.printf("TOTAL: ₱%.2f%n", finalTotal);

        System.out.println("Thank you for visiting J.Felix Café, " + name + "!");
    }
}