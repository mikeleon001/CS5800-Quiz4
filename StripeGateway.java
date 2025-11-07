public class StripeGateway {
    public void charge(double amount, String cardholderName, String cardNumber, String expirationDate) {
        System.out.println("Amount: $" + amount);
        System.out.println("Cardholder: " + cardholderName);
        System.out.println("Card Number: " + cardNumber);
        System.out.println("Expiration: " + expirationDate);
        System.out.println("Status: Payment completed using Stripe");
    }
}
