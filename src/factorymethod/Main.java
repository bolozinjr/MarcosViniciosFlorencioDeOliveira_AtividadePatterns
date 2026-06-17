package factorymethod;

public class Main {
    public static void main(String[] args) {
        String mensagem = "Bem-vindo ao sistema!";

        NotificationService emailService = new NotificationService(new EmailNotificationFactory());
        emailService.sendNotification(mensagem);

        NotificationService smsService = new NotificationService(new SMSNotificationFactory());
        smsService.sendNotification(mensagem);

        NotificationService pushService = new NotificationService(new PushNotificationFactory());
        pushService.sendNotification(mensagem);
    }
}