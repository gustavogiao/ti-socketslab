package pt.estga.ti.sockets.tcp.server;

import pt.estga.ti.sockets.common.Constants;
import pt.estga.ti.sockets.common.StringUtils;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class ReverseServerTCP {

    public static void main(String[] args) {

        int port = Constants.TCP_PORT_EX1;
        System.out.println("[TCP Server] Starting on port " + port);

        try(ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("[TCP Server] Waiting for clients...");

            try (Socket socket = serverSocket.accept()) {
                System.out.println("[TCP Server] Client connected: " + socket.getInetAddress().getHostAddress());

                ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
                out.flush();
                ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

                String msg = (String) in.readObject();
                System.out.println("[TCP Server] Received: " + msg);

                String reversed = StringUtils.reverse(msg);

                out.writeObject(reversed);
                out.flush();

                System.out.println("[TCP Server] Sent: " + reversed);
            }

            System.out.println("[TCP Server] Client disconnected. Shutting down.");

        } catch (IOException e) {
            System.out.println("[TCP Server] IOException: " + e.getMessage());
        }catch (ClassNotFoundException e) {
            System.out.println("[TCP Server] ClassNotFoundException: " + e.getMessage());
        }
    }
}
