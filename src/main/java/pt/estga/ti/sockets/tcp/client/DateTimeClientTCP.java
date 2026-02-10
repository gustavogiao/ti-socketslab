package pt.estga.ti.sockets.tcp.client;

import pt.estga.ti.sockets.common.Constants;
import pt.estga.ti.sockets.model.DateTimeDTO;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class DateTimeClientTCP {

    public static void main(String[] args) {
        try (Socket socket = new Socket(Constants.HOST, Constants.TCP_PORT_EX2)) {

            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            out.flush();
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

            out.writeObject("GET_DATETIME");
            out.flush();

            DateTimeDTO dto = (DateTimeDTO) in.readObject();
            System.out.println("[TCP Client] Current date and time: " + dto);

        } catch (Exception e) {
            System.err.println("[TCP Client] Error: " + e.getMessage());
        }
    }
}
