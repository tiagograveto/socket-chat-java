package tiagoedu;

import tiagoedu.window.ChatClientWindow;
import tiagoedu.window.ServerWindow;

public class Main {

    public static void main(String[] args) {
        int port = Constants.PORT;

        new ServerWindow(port);

        // Fazendo um loop para criar 4 Pessoas com o nome Pessoa <num>
        for (int i = 1; i <= 3; i++) {
            new ChatClientWindow("Pessoa" + i);
        }

    }
}