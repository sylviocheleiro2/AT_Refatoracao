package br.com.infnet.q5;

/**
 * Implementação do canal de notificação para SMS.
 */
public class SmsChannel implements NotificationChannel {
    @Override
    public void send(String message) {
        System.out.println("Sending SMS: " + message);
        // Aqui entraria a lógica real de envio de SMS (ex: integração com um gateway de SMS)
    }
}
