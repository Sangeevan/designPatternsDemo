public class PayPalPayment implements PaymentStrategyMethod {
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using PayPal");
    }
}
