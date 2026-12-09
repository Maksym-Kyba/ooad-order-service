package ua.edu.ucu.apps.orders.mail;

public class BirthdayMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        return new Mail(client.getEmail(), "Happy birthday!",
                MailTemplate.greeting(client) + "\nWishing you a wonderful birthday!");
    }
}
