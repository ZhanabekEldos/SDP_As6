public class PaymentContext {
    private PaymentStrategy strategy;

    // Allows switching strategies at runtime
    public void setPaymentStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    // Executes the selected strategy
    public void executePayment(double amount) {
        if (strategy == null) {
            System.out.println("Payment strategy not selected!");
        } else {
            strategy.pay(amount);
        }
    }
}
