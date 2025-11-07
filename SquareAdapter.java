public class SquareAdapter implements PaymentProcessor {
    private SquareGateway squareGateway;
    private String locationID;

    public SquareAdapter(SquareGateway squareGateway, String locationID) {
        this.squareGateway = squareGateway;
        this.locationID = locationID;
    }

    @Override
    public boolean processPayment(double amount) {
        try {
            squareGateway.processTransaction(amount, locationID);
            return true;
        } catch (Exception e) {
            System.err.println("Square payment failed: " + e.getMessage());
            return false;
        }
    }
}
