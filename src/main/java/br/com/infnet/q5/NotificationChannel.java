package br.com.infnet.q5;

/**
 * Interface que define o contrato para todos os canais de notificação.
 * Qualquer nova forma de notificação precisará implementar esta interface.
 * Isso é a base para a aplicação do polimorfismo.
 */
public interface NotificationChannel
{
    void send(String message);
}
