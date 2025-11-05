public class SquareAdapter implements PaymentProcessor {
    private final SquareGateway squareGateway;
    private final String locationID;

    public SquareAdapter(String locationID) {
        this.squareGateway = new SquareGateway();
        this.locationID = locationID;
    }

    @Override
    public void processPayment(double amount) {
        squareGateway.chargePayment(amount, locationID);
    }
}