// Name: Esther Donkor
// Student ID: 23437411
// Question: 4

public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int parts = (int) Math.ceil(getMessage().length() / 160.0);
        return parts * 0.05;
    }

    @Override
    public void schedule(String dateTime) {
        System.out.println("SMS scheduled for " + dateTime);
    }
}