package pt.estga.ti.sockets.tcp.server;

import pt.estga.ti.sockets.common.Constants;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class DownloadFileServerTCP {
    public static void main(String[] args) {
        System.out.println("[TCP Server] Starting on port" + Constants.TCP_PORT_EX3);

        try(ServerSocket serverSocket = new ServerSocket(Constants.TCP_PORT_EX3)){
            System.out.println("[TCP Server] Waiting for a client...");
            try(Socket socket = serverSocket.accept()){
                System.out.println("[TCP Server] Client connected");

                ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
                ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
                out.flush();

                String fileName = (String) in.readObject();
                System.out.println("[TCP Server] Requested file: " + fileName);

                File baseDir = new File(Constants.FILE_PATH_STRING);
                File file = new File(baseDir, fileName);

                if (!file.exists() || file.isDirectory()) {
                    out.writeObject("ERROR: FILE NOT FOUND");
                    out.flush();
                    System.out.println("[TCP Server] File not found.");
                    return;
                }

                out.writeObject("OK");
                out.flush();

                try (FileInputStream fis = new FileInputStream(file);
                     BufferedInputStream bis = new BufferedInputStream(fis);
                     OutputStream os = socket.getOutputStream()) {

                    byte[] buffer = new byte[Constants.BUFFER_SIZE];
                    int bytesRead;

                    while ((bytesRead = bis.read(buffer)) != -1) {
                        os.write(buffer, 0, bytesRead);
                    }

                    os.flush();
                }

                System.out.println("[TCP Server] File sent successfully.");
            }
        } catch (Exception e) {
            System.err.println("[TCP Server] Error: " + e.getMessage());
        }

    }
}
