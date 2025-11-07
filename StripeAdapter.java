public class StripeAdapter implements PaymentProcessor {
    private StripeGateway stripeGateway;
    private String cardholderName;
    private String cardNumber;
    private String expirationDate;

    public StripeAdapter(StripeGateway stripeGateway, String cardholderName, String cardNumber, 
                        String expirationDate) {
        this.stripeGateway = stripeGateway;
        this.cardholderName = cardholderName;
        this.cardNumber = cardNumber;
        this.expirationDate = expirationDate;

    }

    @Override
    public boolean processPayment(double amount) {
        try {
            stripeGateway.charge(amount, cardholderName, cardNumber, expirationDate);
            return true;
        } catch (Exception e) {
            System.err.println("Stripe payment failed: " + e.getMessage());
            return false;
        }
    }
}
