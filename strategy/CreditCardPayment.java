public class CreditCardPayment implements PaymentStrategyMethod {
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using Credit Card");
    }
}
