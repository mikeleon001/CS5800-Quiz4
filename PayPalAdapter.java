public class PayPalAdapter implements PaymentProcessor {
    private PayPalGateway payPalGateway;
    private String userEmail;

    public PayPalAdapter(PayPalGateway payPayPalGateway, String userEmail) {
        this.payPalGateway = payPayPalGateway;
        this.userEmail = userEmail;
    }

    @Override
    public boolean processPayment(double amount) {
        try {
            payPalGateway.makePayment(amount, userEmail);
            return true;
        } catch (Exception e) {
            System.err.println("PayPal payment failed: " + e.getMessage());
            return false;
        }
    }
}
