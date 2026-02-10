package pt.estga.ti.sockets.udp.client;

import pt.estga.ti.sockets.common.Constants;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class CourseClientUDP {

    public static void main(String[] args) {

        try (DatagramSocket socket = new DatagramSocket();
             Scanner sc = new Scanner(System.in)) {

            System.out.print("[UDP Client] Enter course code: ");
            String courseCode = sc.nextLine();

            InetAddress serverAddress =
                    InetAddress.getByName(Constants.HOST);

            byte[] requestData =
                    courseCode.getBytes(StandardCharsets.UTF_8);

            DatagramPacket request = new DatagramPacket(
                    requestData,
                    requestData.length,
                    serverAddress,
                    Constants.UDP_PORT_EX4
            );

            socket.send(request);

            byte[] buffer = new byte[Constants.BUFFER_SIZE];
            DatagramPacket response =
                    new DatagramPacket(buffer, buffer.length);

            socket.receive(response);

            String result = new String(
                    response.getData(),
                    0,
                    response.getLength(),
                    StandardCharsets.UTF_8
            );

            System.out.println("\n[UDP Client] Server response:");
            System.out.println(result);

        } catch (Exception e) {
            System.err.println("[UDP Client] Error: " + e.getMessage());
        }
    }
}
