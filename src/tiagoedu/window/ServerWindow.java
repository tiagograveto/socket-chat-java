package tiagoedu.window;

import tiagoedu.Constants;
import tiagoedu.entities.Server;

import javax.swing.*;
import java.awt.*;

public class ServerWindow extends JFrame {
    private JTextArea logArea;

    public ServerWindow(int port) {
        setTitle("Servidor");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        logArea = new JTextArea();
        logArea.setEditable(false);
        add(new JScrollPane(logArea), BorderLayout.CENTER);
        setVisible(true);

        logArea.append(Constants.SERVER_INITIATED + "\n");

        new Server(port, logArea);
    }
}
