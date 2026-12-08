package structural.adapter.com.example.java;

import java.util.UUID;

public class LegacyPaymentAdapter implements PaymentProcessor{

    private LegacyPaymentProcessor legacyPaymentProcessor=new LegacyPaymentProcessor();
    
    @Override
    public String initiatePayment(double amount) {
        String transactionId=UUID.randomUUID().toString();
        boolean status=legacyPaymentProcessor.initiatePayment(amount,transactionId);
        if(!status){
            return null;
        }
        String str="From LegacyPaymentAdapter : Payment request initiated with transactionId : "+transactionId+" with amount : "+amount;
        System.out.println(str);
        paymentLogs.put(transactionId, str);
        return transactionId;
    }

    @Override
    public boolean isPaymentSuccessfull(String transactionId) {
       return paymentLogs.get(transactionId)!=null;
    }
}
