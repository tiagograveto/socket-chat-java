package tiagoedu.entities;

import tiagoedu.Constants;
import tiagoedu.entities.enums.Application;
import tiagoedu.entities.enums.PacketType;

import javax.swing.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Set;
import java.util.stream.Collectors;

public class Packet {

    private String host;
    private PacketType type;
    private Application sendTo;
    private String content;

    public Packet(String host, Application sendTo, PacketType type, String content) {
        this.host = host;
        this.sendTo = sendTo;
        this.type = type;
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public String toPrint() {
        String prefix = Constants.SERVER_PREFIX;
        StringBuilder sb = new StringBuilder();
        sb.append("\n");
        sb.append(prefix).append(" Socket:").append("\n");
        sb.append(prefix).append(" Host: ").append(host).append("\n");
        sb.append(prefix).append(" Tipo: ").append(type.name()).append("\n");
        sb.append(prefix).append(" Mandar para: ").append(sendTo.name()).append("\n");
        sb.append(prefix).append(" Conteúdo: ").append(content);
        sb.append("\n");

        return sb.toString();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(host).append("`");
        sb.append(type.getInt()).append("`");
        sb.append(sendTo.getInt()).append("`");
        sb.append(content);

        return sb.toString();
    }

    public void execute (Socket socket, JTextArea textArea) throws IOException {

        textArea.append(toPrint());

        if (type == PacketType.CONNECTION) {
            sendPacket(socket, textArea, new Packet("Server",
                    Application.CLIENT, PacketType.CONNECTION, Constants.CONTENT_CONNECTED
            ));
        }
        else if (type == PacketType.MESSAGE) {
            Set<Client> clients = Constants.clients;
            String[] args = content.split(" ");
            Client client = Constants.getClient(host);

            if (client.isOffline()) {
                sendPacket(socket, textArea, new Packet("Server",
                        Application.CLIENT, PacketType.MESSAGE, Constants.CONTENT_BACK_TO_CHAT
                ));
                client.setOnline(true);
                broadCast("O cliente " + host + " voltou ao chat!");
            }
            if (content.startsWith("/w") && args.length <= 2) {
                sendPacket(socket, textArea, new Packet("Server",
                        Application.CLIENT, PacketType.MESSAGE, Constants.CONTENT_WHISPER_ARGS
                ));

            } else if (content.startsWith("/w") && args.length > 2) {
                String host = args[1];
                Client wClient = Constants.getClient(host);
                String msg = "[W] | [%s]: " + content.split(" ", 3)[2];
                if (wClient != null) {
                    sendPacket(socket, textArea, new Packet("Server",
                            Application.CLIENT, PacketType.MESSAGE, msg
                            .replace("%s", wClient.getHost())
                    ));
                    wClient.appendMessage(msg.replace("%s",  this.host) + "\n");
                } else {
                    sendPacket(socket, textArea, new Packet("Server",
                            Application.CLIENT, PacketType.MESSAGE, Constants.CONTENT_CLIENT_NOT_FOUND
                            .replace("%s", host)
                    ));
                }
            } else if (content.startsWith("/sair")) {
                sendPacket(socket, textArea, new Packet("Server",
                        Application.CLIENT, PacketType.MESSAGE, Constants.CONTENT_LEAVE_CHAT
                ));
                client.setOnline(false);
                broadCast("O cliente " + host + " saiu do chat!");
            }
            else if (content.equalsIgnoreCase("/trocarnome") && args.length == 1) {
                sendPacket(socket, textArea, new Packet("Server",
                        Application.CLIENT, PacketType.MESSAGE, Constants.CONTENT_CHANGE_NAME_ARGS
                ));
            }
            else if (content.startsWith("/trocarnome") && args.length > 1) {
                String newHost = args[1];
                sendPacket(socket, textArea, new Packet("Server",
                        Application.CLIENT, PacketType.MESSAGE, "Trocando o nome para " + newHost
                ));
                broadCast("O cliente " + host + " trocou seu nome para " + newHost);
                client.setHost(newHost);
            }
            else if (content.startsWith("/")) {
                sendPacket(socket, textArea, new Packet("Server",
                        Application.CLIENT, PacketType.MESSAGE, Constants.CONTENT_CMD_NOT_FOUND
                ));
            }
            else {
                String msg = "[" + host + "]: " + content;
                for (Client clientList : clients) {
                    if (clientList.isOffline()) continue;
                    clientList.appendMessage(msg + "\n");

                }
            }
        }

    }

    private void broadCast(String msg) {
        Constants.clients.forEach(
                clientOn -> clientOn.appendMessage(
                        Constants.SERVER_PREFIX + " " + msg + "\n"
                )
        );
    }

    private void sendPacket(Socket socket, JTextArea textArea, Packet packet) throws IOException {
        PrintWriter saida = new PrintWriter(socket.getOutputStream(), true);
        saida.println(packet);
        textArea.append(packet.toPrint());
    }

}
