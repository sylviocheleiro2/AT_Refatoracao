package br.com.infnet.q5;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Serviço de notificação refatorado para usar polimorfismo (Strategy Pattern).

 * Princípio Aberto/Fechado: a classe está aberta para extensão
 * (adicionando novos canais) mas fechada para modificação (o método notifyUser não muda).
 */
public class NotificationService
{
    private final Map<String, NotificationChannel> channels;

    public NotificationService()
    {
        this.channels = new HashMap<>();
        channels.put("EMAIL", new EmailChannel());
        channels.put("SMS", new SmsChannel());
        channels.put("PUSH", new PushChannel());
    }

    /**
     * Notifica um usuário através de um canal específico.
     * O método não sabe os detalhes de como a mensagem é enviada, apenas delega
     * para o canal correto.
     *
     * @param channelName O nome do canal (ex: "EMAIL", "SMS").
     * @param message A mensagem a ser enviada.
     */

    public void notifyUser(String channelName, String message)
    {
        NotificationChannel channel = findChannel(channelName);
        channel.send(message);
    }

    /**
     * Encontra o canal de notificação com base no nome.
     * @param channelName O nome do canal.
     * @return A instância do canal correspondente.
     * @throws IllegalArgumentException se o canal não for encontrado.
     */
    private NotificationChannel findChannel(String channelName)
    {
        return Optional.ofNullable(channels.get(channelName))
                .orElseThrow(() -> new IllegalArgumentException(
                        "Canal de notificação desconhecido: " + channelName));
    }

    // Método para registrar um novo canal dinamicamente, se necessário
    public void registerChannel(String channelName,
                                NotificationChannel channel) {
        channels.put(channelName, channel);
    }
}
