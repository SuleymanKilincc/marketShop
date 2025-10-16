import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String[][] products = {
                {"water", "milk", "tea", "ice tea", "cola", "juice"},
                {"bread", "tortilla", "shawarma", "sandwich", "toast bread"},
                {"cow meat", "lamb meat", "chicken", "duck", "sausage"},
                {"tomato", "cucumber", "pepper", "garlic", "mint", "pickles", "lettuce"},
                {"ketchup", "mayonnaise", "barbeque sauce", "hot sauce", "ranch sauce"}
        };

        double[][] prices = {
                {0.25, 1, 1, 2, 2, 1.5},
                {4, 5, 7, 6, 2},
                {14, 16, 6, 8, 5},
                {1, 1, 2, 3, 3, 4, 2},
                {2, 2.5, 3.75, 3.45, 3.85}
        };

        System.out.println("Drinks\n");
        for (int i = 0; i < products[0].length; i++) {
            System.out.println(products[0][i] + ": " + prices[0][i] + "$");
        }

        System.out.println("-----------\nBreads\n");
        for (int j = 0; j < products[1].length; j++) {
            System.out.println(products[1][j] + ": " + prices[1][j] + "$");
        }

        System.out.println("-----------\nMeats\n");
        for (int k = 0; k < products[2].length; k++) {
            System.out.println(products[2][k] + ": " + prices[2][k] + "$");
        }

        System.out.println("-----------\nVegetables\n");
        for (int l = 0; l < products[3].length; l++) {
            System.out.println(products[3][l] + ": " + prices[3][l] + "$");
        }

        System.out.println("-----------\nSauces\n");
        for (int z = 0; z < products[4].length; z++) {
            System.out.println(products[4][z] + ": " + prices[4][z] + "$");
        }

        Scanner input = new Scanner(System.in);
        double totalAmount = 0.0;

        while (true) {
            System.out.println("\nPlease enter the name of the product you want to add to the cart.");
            System.out.println("You can type 'done' to finish shopping.");
            String userInput = input.nextLine();

            if (userInput.equalsIgnoreCase("done")) {
                break;
            }

            boolean productFound = false;

            for (int m = 0; m < products.length; m++) {
                for (int t = 0; t < products[m].length; t++) {
                    if (products[m][t].equalsIgnoreCase(userInput)) {
                        totalAmount += prices[m][t];
                        System.out.println("-> " + products[m][t] + " added to the cart. New Total: " + totalAmount + "$");
                        productFound = true;
                        break;
                    }
                }
                if (productFound) {
                    break;
                }
            }

            if (!productFound) {
                System.out.println("-> This product could not be found in the menu. Please try again.");
            }
        }

        System.out.println("\n--- Shopping Complete ---");
        System.out.println("Total Amount to Pay: " + totalAmount + "$");
        System.out.println("Enjoy your meal!");
    }
}