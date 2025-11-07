public class PaymentDriver {
    public static void main(String[] args) {
        System.out.println("*** Payment Gateway Adapter Pattern Test ***\n");


        System.out.println("    Part 1: PayPal and Stripe Gateways    \n");

        PayPalGateway payPalGateway = new PayPalGateway();
        PaymentProcessor payPalProcessor = new PayPalAdapter(payPalGateway, "somecustomer@testexample.com");

        StripeGateway stripeGateway = new StripeGateway();
        PaymentProcessor stripeProcessor = new StripeAdapter(stripeGateway, "Misha Clone", "4532123456789010", "11/26");

        System.out.println("Processing payment through PayPal:");
        processTransaction(payPalProcessor, 103.47);

        System.out.println("Processing payment through Stripe:");
        processTransaction(stripeProcessor, 162.53);



        System.out.println("    Part 2: Adding Square Gateway    \n");

        SquareGateway squareGateway = new SquareGateway();
        PaymentProcessor squareProcessor = new SquareAdapter(squareGateway, "537183-STORE-LOCATION");

        System.out.println("Processing payment through Square:");
        processTransaction(squareProcessor, 14.81);


        System.out.println("\n    Part 3: Testing All Gateways    \n");

        System.out.println("Testing PayPal Gateway:");
        processTransaction(payPalProcessor, 24.30);

        System.out.println("Testing Stripe Gateway:");
        processTransaction(stripeProcessor, 32.56);

        System.out.println("Testing Square Gateway:");
        processTransaction(squareProcessor, 22.89);

    }

    private static void processTransaction(PaymentProcessor processor, double amount) {
        boolean success = processor.processPayment(amount);
        if (success) {
                System.out.println("Transaction Successful\n");
        } else {
                System.out.println("Transaction Failed\n");
        }
        
    }
}
