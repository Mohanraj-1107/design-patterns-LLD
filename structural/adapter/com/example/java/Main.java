package structural.adapter.com.example.java;

public class Main {
    public static void main(String[] args) {

        PaymentProcessor inhouseProcessor=new InHousePaymentProcessor();
        CheckoutService inHousePayementcheckoutService=new CheckoutService(inhouseProcessor);
        inHousePayementcheckoutService.pay(100.00);

        PaymentProcessor legacyPaymentProcessor=new LegacyPaymentAdapter();
        CheckoutService legacyCheckoutService=new CheckoutService(legacyPaymentProcessor);
        legacyCheckoutService.pay(200);
        
    }
}
