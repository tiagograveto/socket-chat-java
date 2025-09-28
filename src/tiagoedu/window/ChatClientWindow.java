package tiagoedu.window;


import tiagoedu.Constants;
import tiagoedu.entities.Client;

import javax.swing.*;
import java.awt.*;

public class ChatClientWindow extends JFrame {
    private JTextArea chatArea;
    private JTextField inputField;

    public ChatClientWindow(String host) {
        setTitle(host);
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        inputField = new JTextField();

        add(new JScrollPane(chatArea), BorderLayout.CENTER);
        add(inputField, BorderLayout.SOUTH);

        setVisible(true);

        Client client = new Client(this, chatArea, host);
        Constants.clients.add(client);

        // Listener para quando alguém envia uma mensagem
        inputField.addActionListener(e -> {
            client.type(inputField.getText());
            inputField.setText("");
        });
    }
}
