public class Payment {
    private String paymentID;
    private Order order;
    private String paymentMethod;
    private double amountPaid;
    private boolean paymentSuccessful;

    public Payment(String paymentID, Order order,
                   String paymentMethod, double amountPaid) {
        this.paymentID = paymentID;
        this.order = order;
        this.paymentMethod = paymentMethod;
        this.amountPaid = amountPaid;
        this.paymentSuccessful = false;
    }

    public String getPaymentID() { return paymentID; }
    public Order getOrder() { return order; }
    public String getPaymentMethod() { return paymentMethod; }
    public double getAmountPaid() { return amountPaid; }
    public boolean isPaymentSuccessful() { return paymentSuccessful; }

    public double getAmountDue() {
        return order.calculateTotalAmount();
    }

    public boolean processPayment() {
        paymentSuccessful = amountPaid >= getAmountDue();
        return paymentSuccessful;
    }

    public double getChange() {
        if (paymentSuccessful) return amountPaid - getAmountDue();
        return 0.0;
    }
}
