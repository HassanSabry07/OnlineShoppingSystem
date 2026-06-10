public class RegularCustomer extends Customer {

    private static final double DISCOUNT_RATE = 0.05; // 5%

    public RegularCustomer(int customerId, String customerName, double balance) {
        super(customerId, customerName, balance);
    }

    @Override
    public double calculateDiscount(double total) {
        double discount = total * DISCOUNT_RATE;
        System.out.println("  Regular Customer Discount (5%): -$" + String.format("%.2f", discount));
        return discount;
    }
}
