package pt.estga.ti.sockets.udp.server;

import pt.estga.ti.sockets.common.Constants;

import java.io.File;
import java.io.FileInputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;

public class DownloadFileServerUDP {
    public static void main(String[] args) {
        System.out.println("[UDP Server] Starting on port " + Constants.UDP_PORT_EX3);

        try (DatagramSocket socket = new DatagramSocket(Constants.UDP_PORT_EX3)) {
            byte [] buffer = new byte[Constants.BUFFER_SIZE];
            DatagramPacket request =
                    new DatagramPacket(buffer, buffer.length);

            System.out.println("[UDP Server] Waiting for a request...");
            socket.receive(request);

            String received = new String(
                    request.getData(),
                    0,
                    request.getLength(),
                    StandardCharsets.UTF_8
            );

            System.out.println("[UDP Server] Request received: " + received);

            File baseDir = new File(Constants.FILE_PATH_STRING);
            File file = new File(baseDir, received);

            if (!file.exists() || file.isDirectory()) {

                String errorMsg = "ERROR: FILE NOT FOUND";
                byte[] errorData = errorMsg.getBytes(StandardCharsets.UTF_8);

                DatagramPacket errorPacket = new DatagramPacket(
                        errorData,
                        errorData.length,
                        request.getAddress(),
                        request.getPort()
                );

                socket.send(errorPacket);
                System.out.println("[UDP Server] File not found. Error sent.");

                return;
            }

            System.out.println("[UDP Server] Sending a file...");

            try(FileInputStream fis = new FileInputStream(file)){

                byte [] fileBuffer = new byte[Constants.BUFFER_SIZE];
                int bytesRead;

                while ((bytesRead = fis.read(fileBuffer)) != -1){
                    DatagramPacket dataPacket = new DatagramPacket(
                            fileBuffer,
                            bytesRead,
                            request.getAddress(),
                            request.getPort()
                    );
                    socket.send(dataPacket);
                }

                String eof = "EOF";
                byte[] eofData = eof.getBytes(StandardCharsets.UTF_8);

                DatagramPacket eofPacket = new DatagramPacket(
                        eofData,
                        eofData.length,
                        request.getAddress(),
                        request.getPort()
                );

                socket.send(eofPacket);
                System.out.println("[UDP Server] File sent successfully.");

            }
        }catch (Exception e) {
            System.err.println("[UDP Server] Error: " + e.getMessage());
        }

    }
}
