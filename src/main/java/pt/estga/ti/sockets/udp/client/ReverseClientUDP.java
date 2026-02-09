package pt.estga.ti.sockets.udp.client;

import pt.estga.ti.sockets.common.Constants;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class ReverseClientUDP {

    public static void main(String[] args) {
        try (DatagramSocket socket = new DatagramSocket();
             Scanner sc = new Scanner(System.in)) {

            System.out.println("[UDP Client] Enter a string to reverse:");
            String msg = sc.nextLine();

            byte[] data = msg.getBytes(StandardCharsets.UTF_8);
            InetAddress address = InetAddress.getByName(Constants.HOST);

            DatagramPacket request = new DatagramPacket(
                    data,
                    data.length,
                    address,
                    Constants.UDP_PORT_EX1
            );

            socket.send(request);

            byte[] buffer = new byte[Constants.BUFFER_SIZE];
            DatagramPacket response =
                    new DatagramPacket(buffer, buffer.length);

            socket.receive(response);

            String reversed = new String(
                    response.getData(),
                    0,
                    response.getLength(),
                    StandardCharsets.UTF_8
            );

            System.out.println("[UDP Client] Reversed string: " + reversed);

        } catch (Exception e) {
            System.err.println("[UDP Client] Error: " + e.getMessage());
        }
    }
}
