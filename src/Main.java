import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        List<MenuItem> menu = MenuLoader.loadMenu("data/menu.json");
        Scanner sc = new Scanner(System.in);
        Order order = new Order();

        System.out.println("🍽️ Welcome to NutriOrder Pro!");
        while (true) {
            System.out.println("\nMenu:");
            for (int i = 0; i < menu.size(); i++) {
                System.out.println((i + 1) + ". " + menu.get(i));
            }
            System.out.print("Select item number (0 to finish): ");
            int choice = sc.nextInt();
            if (choice == 0) break;
            if (choice > 0 && choice <= menu.size()) {
                order.addItem(menu.get(choice - 1));
                System.out.println("✅ Added: " + menu.get(choice - 1).name);
            } else {
                System.out.println("❌ Invalid choice.");
            }
        }
        order.printReceipt();
    }
}