package creational.factory.com.example.java;

public class SMSNotificationCreator extends NotificationHandler{

	@Override
	public Notification createNotification() {
		return new SMSNotification();
	}
}
