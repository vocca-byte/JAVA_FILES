import java.util.HashMap;
import java.util.Scanner;
import java.util.Map;
class Weru_Fish{
    private final Map<String, Map<String, Integer>> Stock;
    private final Map<String, Map<String, Integer>> Prices;
    public Weru_Fish(){
        Stock = new HashMap<>();
        Prices = new HashMap<>();

        // Initializing the stock
        Stock.put("Tilapia", new HashMap<String, Integer>() {{
            put("Large", 50);
            put("Normal", 100);
            put("Small", 150);
        }});
        Stock.put("Nile Perch", new HashMap<String, Integer>() {{
            put("Large", 30);
            put("Normal", 60);
            put("Small", 400);
        }});

        // Initializing the prices
        Prices.put("Tilapia", new HashMap<String, Integer>() {{
            put("Large", 150);
            put("Normal", 120);
            put("Small", 80);
        }});
        Prices.put("Nile Perch", new HashMap<String, Integer>() {{
            put("Large", 250);
            put("Normal", 220);
            put("Small", 200);
        }});
    }
        // Function/Class to buy fish
        public void buy () {
            Scanner input = new Scanner(System.in);
            System.out.println("Enter the type of fish you want to buy: ");
            String fishType = input.nextLine();
            System.out.println("Enter the size of fish you want to buy: ");
            String fishSize = input.nextLine();
            System.out.println("Enter the quantity of fish you want to buy: ");
            int quantity = input.nextInt();

            if (Stock.containsKey(fishType) && Stock.get(fishType).containsKey(fishSize)) {
                int availableStock = Stock.get(fishType).get(fishSize);
                if (availableStock >= quantity) {
                    int price = Prices.get(fishType).get(fishSize);
                    int totalCost = price * quantity;
                    System.out.println("\n===== Invoice =====");
                    System.out.println("Fish Type: " + fishType);
                    System.out.println("Fish Size: " + fishSize);
                    System.out.println("Quantity: " + quantity);
                    System.out.println("Price per fish: " + price);
                    System.out.println("The total cost of buying " + quantity);
                    System.out.println(" " + fishSize + " " + fishType + " is " + totalCost);

                    // Update the stock
                    Stock.get(fishType).put(fishSize, availableStock - quantity);
                } else {
                    System.out.println("Sorry, we do not have enough stock for " + quantity + " " + fishSize + " " + fishType);
                }
            } else {
                System.out.println("Sorry, we do not have " + fishSize + " " + fishType);
            }
        }

        // Function/Class to check stock
        public void checkStock (){
            System.out.println("\n===== Stock =====");
            for (String fishType : Stock.keySet()) {
                System.out.println("Fish Type: " + fishType);
                for (String fishSize : Stock.get(fishType).keySet()) {
                    System.out.println(" " + fishSize + ": " + Stock.get(fishType).get(fishSize));
                }
            }
            System.out.println("======================================================");
        }

        // Function/Class to update stock
        public void updateStock (){
            Scanner input = new Scanner(System.in);
            System.out.println("Enter the type of fish you want to update stock for: ");
            String fishType = input.nextLine();
            System.out.println("Enter the size of fish you want to update stock for: ");
            String fishSize;
                fishSize = input.nextLine();
            System.out.println("Enter the quantity of fish you want to add to the stock: ");
            int quantity = input.nextInt();

            if (Stock.containsKey(fishType) && Stock.get(fishType).containsKey(fishSize)) {
                int availableStock = Stock.get(fishType).get(fishSize);
                Stock.get(fishType).put(fishSize, availableStock + quantity);
                System.out.println("Stock updated successfully!");
            } else {
                System.out.println("Sorry, we do not have " + fishSize + " " + fishType);
            }
        }
    public static void main(String[] args){
        // Main function to run the program
        System.out.println("Welcome to the fish Shop.\n");
        System.out.println("This is a Fish Shop that sells different types of Fish.\n");
        System.out.println("The types of fish we sell are:\n1. Tilapia\n2. Nile Perch\n");
        Weru_Fish fish = new Weru_Fish();
        Scanner input = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== Menu =====");
            System.out.println("1. Buy Fish");
            System.out.println("2. Check Stock");
            System.out.println("3. Update Stock");
            System.out.println("4. Exit");
            System.out.println("Enter your choice: ");
            int choice = input.nextInt();
            switch (choice) {
                case 1 -> fish.buy();
                case 2 -> fish.checkStock();
                case 3 -> fish.updateStock();
                case 4 -> System.exit(0);
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}