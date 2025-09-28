package tiagoedu.utils;

import tiagoedu.Constants;
import tiagoedu.entities.Packet;
import tiagoedu.entities.enums.Application;
import tiagoedu.entities.enums.PacketType;
import tiagoedu.exception.MessageParsingException;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;

public class PacketReader {


    public static Packet read(String socketResponse) throws IOException {
        String[] response = socketResponse.split("`");
        if (response.length != 4) {
            throw new MessageParsingException("O conteúdo do pacote não é válido");
        }

        String host = response[0];

        PacketType packetType = PacketType.fromInt(Integer.parseInt(response[1]));
        if (packetType == null) {
            throw new MessageParsingException("O valor de PacketType não é válido");
        }

        Application application = Application.fromInt(Integer.parseInt(response[2]));
        if (application == null) {
            throw new MessageParsingException("O valor de Application não é válido");
        }

        String content = response[3];

        return new Packet(host, application, packetType, content);
    }

}
