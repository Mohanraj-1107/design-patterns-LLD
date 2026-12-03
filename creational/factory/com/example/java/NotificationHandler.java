package creational.factory.com.example.java;

public abstract class NotificationHandler {

    public abstract Notification createNotification();

    public String sendNotification(String message){
        Notification notification=createNotification();
        return notification.sendNotification(message);
    }
}
