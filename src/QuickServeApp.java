import javax.swing.JOptionPane;

public class QuickServeApp {

    public static void main(String[] args) {

        String name = JOptionPane.showInputDialog("Enter Customer Name:");
        String studentNumber = JOptionPane.showInputDialog("Enter Student Number:");
        String item = JOptionPane.showInputDialog("Enter Item Ordered:");

        int quantity = Integer.parseInt(
                JOptionPane.showInputDialog("Enter Quantity:")
        );

        double price = Double.parseDouble(
                JOptionPane.showInputDialog("Enter Price Per Item:")
        );

        Order order = new Order(name, studentNumber, item, quantity, price);

        double subtotal = order.calculateSubtotal();
        double discount = order.calculateDiscount();
        double vat = order.calculateVAT();
        double total = order.calculateTotal();

        String receipt =
                "===== Campus QuickServe Receipt =====\n\n" +
                "Customer: " + order.getCustomerName() + "\n" +
                "Student Number: " + order.getStudentNumber() + "\n\n" +

                "Item: " + order.getItemOrdered() + "\n" +
                "Quantity: " + order.getQuantity() + "\n" +
                "Price Per Item: R" + order.getPricePerItem() + "\n\n" +

                "Subtotal: R" + String.format("%.2f", subtotal) + "\n" +
                "Discount Applied: R" + String.format("%.2f", discount) + "\n" +
                "VAT (15%): R" + String.format("%.2f", vat) + "\n\n" +

                "FINAL TOTAL: R" + String.format("%.2f", total);

        JOptionPane.showMessageDialog(null, receipt);
    }
}