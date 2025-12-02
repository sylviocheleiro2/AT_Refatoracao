package br.com.infnet.q5;

/**
 * Implementação do canal de notificação para Push Notification.
 */
public class PushChannel implements NotificationChannel {
    @Override
    public void send(String message) {
        System.out.println("Sending PUSH: " + message);
        // Aqui entraria a lógica real de envio de Push (ex: integração com Firebase/APNS)
    }
}
