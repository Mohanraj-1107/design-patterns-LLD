package creational.factory.com.example.java;

public class Main {
    public static void main(String[] args) {
        NotificationHandler emailNotificationCreator=new EmailNotificationCreator();
        emailNotificationCreator.sendNotification("Hello : 1");

        NotificationHandler smsNotificationCreator=new SMSNotificationCreator();
        smsNotificationCreator.sendNotification("Hello : 2");

        NotificationHandler whatsappNotificationCreator=new WhatsappNotificationCreator();
        whatsappNotificationCreator.sendNotification("Hello : 3");

    }
}
