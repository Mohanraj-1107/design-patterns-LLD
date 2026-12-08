package structural.adapter.com.example.java;

import java.util.UUID;

public class InHousePaymentProcessor implements PaymentProcessor {

    @Override
    public String initiatePayment(double amount) {
        if(amount<=0){
            throw new RuntimeException("Entered amount is not valid");
        }
        String transactionId=UUID.randomUUID().toString();
        String str="From InHousePaymentProcessor : Payment request initiated with transactionId : "+transactionId+" with amount : "+amount;
        System.out.println(str);
        paymentLogs.put(transactionId, str);
        return transactionId;
    }

    @Override
    public boolean isPaymentSuccessfull(String transactionId) {
       return paymentLogs.get(transactionId)!=null;
    }
}
