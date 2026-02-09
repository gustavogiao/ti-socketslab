package pt.estga.ti.sockets.udp.server;

import pt.estga.ti.sockets.common.Constants;
import pt.estga.ti.sockets.common.StringUtils;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;

public class ReverseServerUDP {

    public static void main(String[] args) {
        int port = Constants.UDP_PORT_EX1;
        System.out.println("[UDP Server] is listening on port " + port);

        try (DatagramSocket socket = new DatagramSocket(port)) {

            byte[] buffer = new byte[Constants.BUFFER_SIZE];
            DatagramPacket request =
                    new DatagramPacket(buffer, buffer.length);

            System.out.println("[UDP Server] is waiting for a request...");
            socket.receive(request);

            String received = new String(
                    request.getData(),
                    0,
                    request.getLength(),
                    StandardCharsets.UTF_8
            );

            System.out.println("[UDP Server] received: " + received);

            String reversed = StringUtils.reverse(received);
            byte[] responseData =
                    reversed.getBytes(StandardCharsets.UTF_8);

            DatagramPacket response = new DatagramPacket(
                    responseData,
                    responseData.length,
                    request.getAddress(),
                    request.getPort()
            );

            socket.send(response);
            System.out.println("[UDP Server] sent response: " + reversed);
        } catch (Exception e) {
            System.err.println("[UDP Server] Error: " + e.getMessage());
        }
    }
}
