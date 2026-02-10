package pt.estga.ti.sockets.udp.server;

import pt.estga.ti.sockets.common.Constants;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateTimeServerUDP {

    public static void main(String[] args) {
        System.out.println("[UDP Server] Starting on port " + Constants.UDP_PORT_EX2);

        try (DatagramSocket socket = new DatagramSocket(Constants.UDP_PORT_EX2)) {

            byte[] buffer = new byte[Constants.BUFFER_SIZE];
            DatagramPacket request =
                    new DatagramPacket(buffer, buffer.length);

            System.out.println("[UDP Server] Waiting for request...");
            socket.receive(request);

            String received = new String(
                    request.getData(),
                    0,
                    request.getLength(),
                    StandardCharsets.UTF_8
            );

            System.out.println("[UDP Server] Request received: " + received);

            String dateTime = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")
            );

            byte[] responseData = dateTime.getBytes(StandardCharsets.UTF_8);

            DatagramPacket response = new DatagramPacket(
                    responseData,
                    responseData.length,
                    request.getAddress(),
                    request.getPort()
            );

            socket.send(response);
            System.out.println("[UDP Server] DateTime sent: " + dateTime);

        } catch (Exception e) {
            System.err.println("[UDP Server] Error: " + e.getMessage());
        }
    }
}
