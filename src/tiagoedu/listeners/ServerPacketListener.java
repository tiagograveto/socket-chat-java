package tiagoedu.listeners;

import tiagoedu.entities.Packet;
import tiagoedu.utils.PacketReader;

import javax.swing.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;

public class ServerPacketListener extends Thread implements Runnable {

    private Socket clientSocket;
    private JTextArea textArea;

    public ServerPacketListener(Socket clientSocket, JTextArea textArea) {
        this.clientSocket = clientSocket;
        this.textArea = textArea;
    }

    @Override
    public void run() {
        super.run();
        try {
            BufferedReader entrada = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            String linha;
            while ((linha = entrada.readLine()) != null) {
                Packet packet = PacketReader.read(linha);
                packet.execute(clientSocket, textArea);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
