package creational.factory.com.example.java;

public class WhatsappNotificationCreator extends NotificationHandler{

	@Override
	public Notification createNotification() {
		return new WhatsappNotification();
	}
        
}
