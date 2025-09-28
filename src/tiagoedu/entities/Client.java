package tiagoedu.entities;

import tiagoedu.Constants;
import tiagoedu.entities.enums.Application;
import tiagoedu.entities.enums.PacketType;
import tiagoedu.listeners.ClientPacketListener;
import tiagoedu.utils.PacketReader;

import javax.swing.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {

    private JFrame frame;
    private Socket socket;
    private JTextArea textArea;
    private String host;
    private boolean online;

    public Client(JFrame frame, JTextArea textArea, String host) {
        this.frame = frame;
        this.socket = null;
        this.textArea = textArea;
        this.host = host;
        this.online = true;
        this.connectToServer();
        this.textArea.append(Constants.CONTENT_COMMANDS);
    }

    public boolean isOffline() {
        return !online;
    }

    public void setOnline(boolean online) {
        this.online = online;
    }

    public void setHost(String host) {
        this.host = host;
        // Trocando o nome do frame também, para que seja mais fácil
        // a visualização na demo
        this.frame.setTitle(host);
    }

    public String getHost() {
        return host;
    }

    public void appendMessage(String msg) {
        this.textArea.append(msg);
    }

    public void connectToServer() {
        final String hostUrl = Constants.HOST_URL;
        final int port = Constants.PORT;

        Thread thread = new Thread(() -> {
            try {
                this.socket = new Socket(hostUrl, port);
                PrintWriter saida = new PrintWriter(socket.getOutputStream(), true);

                String msg = Constants.CONTENT_CONNECTING;

                // Criar packet para conectar ao Servidor
                Packet packet = new Packet(this.host, Application.SERVER, PacketType.CONNECTION, msg);
                saida.println(packet);
                textArea.append(msg + "\n");

                Thread serverListener = new ClientPacketListener(socket, textArea);
                serverListener.start();

                Thread.currentThread().interrupt();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        thread.start();
    }

    public void type(String content) {
        // Verificação se o conteúdo é vázio importante por causa do enter no JFrame
        if (content.isEmpty()) return;

        Packet packet = new Packet(this.host, Application.SERVER, PacketType.MESSAGE, content);
        try {
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            out.println(packet);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
