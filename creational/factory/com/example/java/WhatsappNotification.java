package creational.factory.com.example.java;

public class WhatsappNotification implements Notification {

	@Override
	public String sendNotification(String messgage) {
		System.out.println("From Whatsapp notification : "+messgage);
        return "From whatsapp";
	}
}
