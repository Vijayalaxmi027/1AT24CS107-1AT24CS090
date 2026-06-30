import java.util.ArrayList;

public class Bill {
    private ArrayList<MenuItem> items = new ArrayList<>();
    private ArrayList<Integer> quantities = new ArrayList<>();

    public void addItem(MenuItem item, int qty) {
        items.add(item);
        quantities.add(qty);
    }

    public double getSubtotal() {
        double subtotal = 0;
        for (int i = 0; i < items.size(); i++) {
            subtotal += items.get(i).getPrice() * quantities.get(i);
        }
        return subtotal;
    }

    public double getGST() { return getSubtotal() * 0.05; }
    public double getServiceCharge() { return getSubtotal() * 0.02; }
    public double getDiscount() { return 20.0; }
    public double getNetPayable() {
        return getSubtotal() + getGST() + getServiceCharge() - getDiscount();
    }

    public void printReceipt() {
        System.out.println("========================================================");
        System.out.println("                    FINAL RECEIPT");
        System.out.println("========================================================");
        System.out.println("Invoice No : GP1001\n");
        System.out.println("--------------------------------------------------------");
        System.out.println("Item                 Qty     Price(Rs.)      Total(Rs.)");
        System.out.println("--------------------------------------------------------");

        for (int i = 0; i < items.size(); i++) {
            MenuItem item = items.get(i);
            int qty = quantities.get(i);
            double total = item.getPrice() * qty;
            System.out.printf("%-20s %5d %12.2f %12.2f\n",
                    item.getName(), qty, item.getPrice(), total);
        }

        System.out.println("--------------------------------------------------------");
        System.out.printf("Subtotal                               Rs. %10.2f\n", getSubtotal());
        System.out.printf("GST (5%%)                               Rs. %10.2f\n", getGST());
        System.out.printf("Service Charge (2%%)                    Rs. %10.2f\n", getServiceCharge());
        System.out.printf("Discount                               Rs. %10.2f\n", getDiscount());
        System.out.println("--------------------------------------------------------");
        System.out.printf("NET PAYABLE                            Rs. %10.2f\n", getNetPayable());
        System.out.println("--------------------------------------------------------");
        System.out.println("Payment Mode : UPI");
        System.out.println("Transaction ID : TXN547896325");
        System.out.println("Payment Status : SUCCESSFUL");
        System.out.println("========================================================");
        System.out.println("        Thank You for Visiting GRAND PALACE!");
        System.out.println("        *****  Visit Again!  *****");
        System.out.println("========================================================");
    }
}
