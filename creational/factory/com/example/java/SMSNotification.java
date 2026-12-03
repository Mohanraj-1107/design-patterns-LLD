package creational.factory.com.example.java;

public class SMSNotification implements Notification {

	@Override
	public String sendNotification(String messgage) {
		System.out.println("From SMSNotification : "+messgage);
        return "From SMS notification";
	}
    
}
