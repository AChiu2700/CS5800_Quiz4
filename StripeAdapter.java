public class StripeAdapter implements PaymentProcessor {
    private final StripeGateway stripeGateway;
    private final String cardHolderName;
    private final String cardNumber;
    private final String expirationDate;


    public StripeAdapter(String cardHolderName, String cardNumber, String expirationDate) {
        this.stripeGateway = new StripeGateway();
        this.cardHolderName = cardHolderName;
        this.cardNumber = cardNumber;
        this.expirationDate = expirationDate;
    }

    @Override
    public void processPayment(double amount) {
        stripeGateway.chargepayment(amount, cardHolderName, cardNumber, expirationDate);
    }
}