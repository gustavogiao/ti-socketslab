package pt.estga.ti.sockets.tcp.server;

import pt.estga.ti.sockets.common.Constants;
import pt.estga.ti.sockets.model.DateTimeDTO;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class DateTimeServerTCP {

    public static void main(String[] args) {
        int port = Constants.TCP_PORT_EX2;
        System.out.println("[TCP Server] Starting on port " + port);

        try(ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("[TCP Server] Waiting for client...");

            try(Socket socket = serverSocket.accept()){
                System.out.println("[TCP Server] Client connected: " + socket.getInetAddress());

                ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
                out.flush();
                ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

                in.readObject();

                DateTimeDTO dateTimeDTO = new DateTimeDTO(java.time.LocalDateTime.now());
                out.writeObject(dateTimeDTO);
                out.flush();

                System.out.println("[TCP Server] Sent date and time to client: " + dateTimeDTO);
            }
        }catch (Exception e) {
            System.err.println("[TCP Server] Error: " + e.getMessage());
        }
    }

}
