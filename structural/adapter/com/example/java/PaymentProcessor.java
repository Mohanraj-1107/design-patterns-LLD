package structural.adapter.com.example.java;

import java.util.HashMap;
import java.util.Map;

public interface PaymentProcessor {

    public  Map<String,String> paymentLogs=new HashMap<>();
    public String initiatePayment(double amount);
    public boolean isPaymentSuccessfull(String transactionId);
    
    public default String getLog(String transactionId){
        return paymentLogs.getOrDefault(transactionId,"");
    }
}
