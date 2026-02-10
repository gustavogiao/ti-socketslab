package pt.estga.ti.sockets.udp.client;

import pt.estga.ti.sockets.common.Constants;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;

public class DateTimeClientUDP {

    public static void main(String[] args) {
        try (DatagramSocket socket = new DatagramSocket()) {

            String requestMsg = "GET_DATETIME";
            byte[] requestData = requestMsg.getBytes(StandardCharsets.UTF_8);

            InetAddress address = InetAddress.getByName(Constants.HOST);

            DatagramPacket request = new DatagramPacket(
                    requestData,
                    requestData.length,
                    address,
                    Constants.UDP_PORT_EX2
            );

            socket.send(request);

            byte[] buffer = new byte[Constants.BUFFER_SIZE];
            DatagramPacket response =
                    new DatagramPacket(buffer, buffer.length);

            socket.receive(response);

            String dateTime = new String(
                    response.getData(),
                    0,
                    response.getLength(),
                    StandardCharsets.UTF_8
            );

            System.out.println("[UDP Client] Current date and time: " + dateTime);

        } catch (Exception e) {
            System.err.println("[UDP Client] Error: " + e.getMessage());
        }
    }
}
