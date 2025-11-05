public class StripeGateway {
    public void chargepayment(double paymentAmount, String cardHolderName, String cardNumber, String expirationDate){
        System.out.println("\nProcessing Stripe payment:");
        System.out.println("  Amount: $" + String.format("%.2f", paymentAmount));
        System.out.println("  Cardholder Name: " + cardHolderName);
        System.out.println("  Card: **** **** **** " + cardNumber.substring(cardNumber.length() - 4));
        System.out.println("  Expiration: " + expirationDate);
    }
}