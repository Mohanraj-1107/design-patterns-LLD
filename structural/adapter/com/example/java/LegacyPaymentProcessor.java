package structural.adapter.com.example.java;

public class LegacyPaymentProcessor {

    public boolean initiatePayment(double amount,String transactionId) {
        if(amount<=0){
            throw new RuntimeException("Entered amount is not valid");
        }
        System.out.println("From LegacyPaymentProcessor : transaction initiated with amount : "+amount+" id : "+transactionId);
        return true;
    }
}
