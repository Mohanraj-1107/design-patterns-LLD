package creational.factory.com.example.java;

public class EmailNotification implements Notification {
    
    @Override
	public String sendNotification(String messgage) {
		System.out.println("From Email Notification : "+messgage);
        return "From Email notification";
	}
}
