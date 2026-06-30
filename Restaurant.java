import java.util.Scanner;

public class Restaurant {
    private MenuItem[] menu;

    public Restaurant() {
        menu = new MenuItem[] {
            new MenuItem(1, "Veg Burger", 120.00),
            new MenuItem(2, "Pizza", 250.00),
            new MenuItem(3, "Sandwich", 100.00),
            new MenuItem(4, "Coffee", 80.00),
            new MenuItem(5, "French Fries", 150.00),
            new MenuItem(6, "Pasta", 180.00),
            new MenuItem(7, "Cold Drink", 60.00),
            new MenuItem(8, "Ice Cream", 100.00)
        };
    }

    public void showMenu() {
        System.out.println("========================= MENU =========================");
        System.out.println("ID   ITEM                     PRICE (Rs.)");
        System.out.println("--------------------------------------------------------");
        for (MenuItem item : menu) {
            System.out.printf("%-4d %-20s %10.2f\n", item.getId(), item.getName(), item.getPrice());
        }
        System.out.println("0    Finish Order");
        System.out.println("--------------------------------------------------------");
    }

    public MenuItem getItemById(int id) {
        for (MenuItem item : menu) {
            if (item.getId() == id) return item;
        }
        return null;
    }
}
