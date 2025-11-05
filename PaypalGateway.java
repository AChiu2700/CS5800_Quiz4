public class PaypalGateway {
    public void makePayment (double amount, String email) {
        System.out.println("\nProcessing PayPal payment:");
        System.out.println("  Amount: $" + String.format("%.2f", amount));
        System.out.println("  Email:" + email);
    }
}