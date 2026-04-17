public class PaymentContext {
    private PaymentStrategyMethod strategy;

    public void setStrategy(PaymentStrategyMethod strategy) {
        this.strategy = strategy;
    }

    public void executePayment(int amount) {
        strategy.pay(amount);
    }
}
