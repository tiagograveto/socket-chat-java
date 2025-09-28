package tiagoedu.entities;

import tiagoedu.Constants;
import tiagoedu.listeners.ServerPacketListener;

import javax.swing.*;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    private int port;
    private JTextArea textArea;

    public Server(int port, JTextArea textArea) {
        this.port = port;
        this.textArea = textArea;
        init();
    }

    public void init() {
        Thread thread = new Thread(() -> {
            try {

                ServerSocket serverSocket = new ServerSocket(this.port);
                this.log("Servidor iniciado na porta " + this.port);

                while (true) {
                    Socket clientSocket = serverSocket.accept();
                    this.log("Inicializando listener de pacotes.");
                    Thread serverListener = new ServerPacketListener(clientSocket, textArea);
                    serverListener.start();
                }

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        thread.start();
    }

    private void log(String message) {
        this.textArea.append(Constants.SERVER_PREFIX + " " + message + "\n");
    }
}
