public class SquareGateway {
    public void processTransaction(double amount, String locationID) {
        System.out.println("Amount: $" + amount);
        System.out.println("Location ID: " + locationID);
        System.out.println("Status: Payment completed using Square");
    }
}