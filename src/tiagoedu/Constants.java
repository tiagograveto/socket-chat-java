package tiagoedu;

import tiagoedu.entities.Client;

import java.util.HashSet;
import java.util.Set;

public class Constants {

    public static String HOST_URL = "localhost";
    public static int PORT = 12345;
    public static String SERVER_PREFIX = "[Servidor]";

    // Mensagens enviadas para o frame Cliente
    public static String CONTENT_CONNECTING = "Conectando ao servidor...";
    public static String CONTENT_CONNECTED = "Conectado com sucesso!";
    public static String CONTENT_BACK_TO_CHAT = "Você voltou ao chat com sucesso";
    public static String CONTENT_LEAVE_CHAT = "Você saiu do chat com sucesso";
    public static String CONTENT_CHANGE_NAME_ARGS = "Mau uso de comando, utilize /trocarnome <nome>";
    public static String CONTENT_WHISPER_ARGS = "Mau uso de comando, utilize /w <host> <msg>";
    public static String CONTENT_CLIENT_NOT_FOUND = "Cliente %s não foi encontrado ativo.";
    public static String CONTENT_CMD_NOT_FOUND = "Comando não encontrado.";
    public static String CONTENT_COMMANDS = """
            Bem-vindo ao Chat Global, comandos disponíveis:
            
            ➔ /trocarnome <host> : Para trocar o seu nome de host
            ➔ /sair : Para sair do chat atual que você está
            ➔ /w <host> <msg> : Para enviar uma mensagem para um host
            
            """;

    // Mensagens enviadas para o frame Server
    public static String SERVER_INITIATED = SERVER_PREFIX + " Servidor ligado com sucesso";

    public static Set<Client> clients = new HashSet<>();

    public static Client getClient(String host) {
        return clients.stream()
                .filter(client -> client.getHost().equalsIgnoreCase(host))
                .findFirst().orElse(null);
    }
}
