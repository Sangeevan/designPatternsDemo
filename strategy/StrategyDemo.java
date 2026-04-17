public class StrategyDemo {
    public static void main(String[] args) {
        PaymentContext context = new PaymentContext();

        context.setStrategy(new PayPalPayment());
        context.executePayment(500);

        context.setStrategy(new CreditCardPayment());
        context.executePayment(1000);
    }
}
