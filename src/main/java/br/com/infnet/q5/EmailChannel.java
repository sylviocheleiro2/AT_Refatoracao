package br.com.infnet.q5;

/**
 * Implementação do canal de notificação para E-mail.
 */
public class EmailChannel implements NotificationChannel
{
    @Override
    public void send(String message) {
        System.out.println("Sending EMAIL: " + message);
        // Aqui entraria a lógica real de envio de e-mail (ex: usando JavaMail API)
    }
}
