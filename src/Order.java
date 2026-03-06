public class Order {
   //Information needed to generate receipt
    private String customerName;
    private String studentNumber;
    private String itemOrdered;
    private int quantity;
    private double pricePerItem;
    
    //VAT/Value added tax 
    public static final double VAT_RATE = 0.15;
        //caclculations
    public Order(String customerName, String studentNumber, String itemOrdered, int quantity, double pricePerItem) {
        this.customerName = customerName;
        this.studentNumber = studentNumber;
        this.itemOrdered = itemOrdered;
        this.quantity = quantity;
        this.pricePerItem = pricePerItem;
    }

    public double calculateSubtotal() {
        return quantity * pricePerItem;
    }

    public double calculateDiscount() {
        if (quantity > 3) {
            return calculateSubtotal() * 0.10;
        }
        return 0;
    }

    public double calculateVAT() {
        double afterDiscount = calculateSubtotal() - calculateDiscount();
        return afterDiscount * VAT_RATE;
    }

    public double calculateTotal() {
        return calculateSubtotal() - calculateDiscount() + calculateVAT();
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public String getItemOrdered() {
        return itemOrdered;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPricePerItem() {
        return pricePerItem;
    }
}