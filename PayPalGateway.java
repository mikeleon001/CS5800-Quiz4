public class PayPalGateway {
    public void makePayment(double amount, String email) {
        System.out.println("Amount: $" + amount);
        System.out.println("User Email: " + email);
        System.out.println("Status: Payment completed using PayPal");
    }
}
