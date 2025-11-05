public class PaymentDriver {
    public static void main(String[] args) {
        PaymentProcessor paypal = new PaypalAdapter("dot@dot.com");
        PaymentProcessor stripe = new StripeAdapter("Anna Chiu", "2008 1237 2812", "04/27");
        PaymentProcessor square = new SquareAdapter("N.UPLAND-3927");

        paypal.processPayment(22.0);
        stripe.processPayment(145.0);
        square.processPayment(35.5);
    }
}