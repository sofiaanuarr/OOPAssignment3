import java.math.BigDecimal;
import java.math.RoundingMode;

public class Order {
    private String orderID;
    private Customer customer;
    private Cafe cafe;
    private double orderAmount;

    public Order(String orderID, Customer customer, Cafe cafe, double orderAmount) {
        this.orderID = orderID;
        this.customer = customer;
        this.cafe = cafe;
        setOrderAmount(orderAmount);
    }

    public String getOrderID() { return orderID; }
    public Customer getCustomer() { return customer; }
    public Cafe getCafe() { return cafe; }
    public double getOrderAmount() { return orderAmount; }

    public void setOrderAmount(double orderAmount) {
        if (orderAmount > 0 && Double.isFinite(orderAmount)) {
            this.orderAmount = orderAmount;
        }
    }

    public double calculateExtraCharge() {
        return cafe.calculateExtraCharge(orderAmount);
    }

    public double calculateTotalAmount() {
        double total = orderAmount + calculateExtraCharge();
        return BigDecimal.valueOf(total)
            .setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
}
