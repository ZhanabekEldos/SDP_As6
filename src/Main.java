public class Main {
    public static void main(String[] args) {
        PaymentContext context = new PaymentContext();

        // Choose Credit Card payment
        context.setPaymentStrategy(new CreditCardPayment());
        context.executePayment(150.0);

        // Switch to PayPal
        context.setPaymentStrategy(new PayPalPayment());
        context.executePayment(200.0);

        // Switch to Crypto
        context.setPaymentStrategy(new CryptoPayment());
        context.executePayment(300.0);
    }
}
