import java.util.Scanner;

public class RestaurantBillingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Restaurant restaurant = new Restaurant();
        Bill bill = new Bill();

        int choice, qty;
        do {
            restaurant.showMenu();
            System.out.print("Enter Item Number : ");
            choice = sc.nextInt();
            if (choice == 0) break;

            System.out.print("Enter Quantity    : ");
            qty = sc.nextInt();

            MenuItem item = restaurant.getItemById(choice);
            if (item != null) {
                bill.addItem(item, qty);
                System.out.println(item.getName() + " added successfully.\n");
            } else {
                System.out.println("Invalid choice!\n");
            }
        } while (choice != 0);

        bill.printReceipt();
        sc.close();
    }
}
