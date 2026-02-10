package pt.estga.ti.sockets.udp.client;

import pt.estga.ti.sockets.common.Constants;

import java.io.File;
import java.io.FileOutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class DownloadFileClientUDP {

    public static void main(String[] args) {

        try (DatagramSocket socket = new DatagramSocket();
             Scanner sc = new Scanner(System.in)) {

            System.out.print("[UDP Client] Enter file name to download: ");
            String fileName = sc.nextLine();

            InetAddress serverAddress = InetAddress.getByName(Constants.HOST);

            byte[] requestData = fileName.getBytes(StandardCharsets.UTF_8);

            DatagramPacket request = new DatagramPacket(
                    requestData,
                    requestData.length,
                    serverAddress,
                    Constants.UDP_PORT_EX3
            );

            socket.send(request);

            File outputDir = new File(Constants.CLIENT_DOWNLOADS_PATH);
            if (!outputDir.exists()) {
                outputDir.mkdir();
            }

            File outputFile = new File(outputDir, fileName);

            try (FileOutputStream fos = new FileOutputStream(outputFile)) {

                byte[] buffer = new byte[Constants.BUFFER_SIZE];

                while (true) {
                    DatagramPacket response =
                            new DatagramPacket(buffer, buffer.length);

                    socket.receive(response);

                    String msg = new String(
                            response.getData(),
                            0,
                            response.getLength(),
                            StandardCharsets.UTF_8
                    );

                    if (msg.equals("ERROR: FILE NOT FOUND")) {
                        System.out.println("[UDP Client] File not found on server.");
                        outputFile.delete();
                        break;
                    }

                    if (msg.equals("EOF")) {
                        System.out.println("[UDP Client] Download completed.");
                        break;
                    }

                    fos.write(response.getData(), 0, response.getLength());
                }
            }

        } catch (Exception e) {
            System.err.println("[UDP Client] Error: " + e.getMessage());
        }
    }
}
