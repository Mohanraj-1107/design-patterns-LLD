package structural.adapter.com.example.java;

public class CheckoutService {
    
    private PaymentProcessor paymentProcessor;

    public CheckoutService(PaymentProcessor paymentProcessor){
        this.paymentProcessor=paymentProcessor;
    }

    public boolean pay(double amount){
        String transactionId=paymentProcessor.initiatePayment(amount);
        System.out.println("From Checkout Service : Payment request received with amount : "+amount);
        System.out.println("Transaction initiated : "+transactionId);
        return paymentProcessor.isPaymentSuccessfull(transactionId);
    }
}
