public class PaypalAdapter implements PaymentProcessor {
    private final PaypalGateway paypalGateway;
    private final String email;

    public PaypalAdapter(String email) {
        this.paypalGateway = new PaypalGateway();
        this.email = email;
    }

    @Override
    public void processPayment(double amount) {
        paypalGateway.makePayment(amount, email);
    }
}