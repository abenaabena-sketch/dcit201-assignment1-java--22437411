// Name: Esther Donkor
// Student ID: 23437411
// Question: 4

public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String email = getRecipient();
        int atPosition = email.indexOf("@");

        return atPosition > 0
                && email.indexOf(".", atPosition) > atPosition + 1
                && email.indexOf(".", atPosition) < email.length() - 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public void schedule(String dateTime) {
        System.out.println("Email scheduled for " + dateTime);
    }
}