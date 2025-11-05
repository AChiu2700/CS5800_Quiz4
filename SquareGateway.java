public class SquareGateway {
    public void chargePayment(double amount, String locationID) {
        System.out.println("\nProcessing Square payment: ");
        System.out.println("  Amount: $" + amount );
        System.out.println("  At location " + locationID);
    }
}