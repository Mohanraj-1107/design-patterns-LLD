package creational.factory.com.example.java;

public class EmailNotificationCreator extends NotificationHandler {

	@Override
	public Notification createNotification() {
		return new EmailNotification();
	}
}
