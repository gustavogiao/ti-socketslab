package pt.estga.ti.sockets.tcp.client;

import pt.estga.ti.sockets.common.Constants;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class DownloadFileClientTCP {

    public static void main(String[] args) {

        try (Socket socket =
                     new Socket(Constants.HOST, Constants.TCP_PORT_EX3);
             Scanner sc = new Scanner(System.in)) {

            ObjectOutputStream out =
                    new ObjectOutputStream(socket.getOutputStream());
            out.flush();
            ObjectInputStream in =
                    new ObjectInputStream(socket.getInputStream());

            System.out.print("[TCP Client] Enter file name to download: ");
            String fileName = sc.nextLine();

            out.writeObject(fileName);
            out.flush();

            String response = (String) in.readObject();

            if (response.equals("ERROR: FILE NOT FOUND")) {
                System.out.println("[TCP Client] File not found on server.");
                return;
            }

            File outputDir = new File(Constants.CLIENT_DOWNLOADS_PATH);
            if (!outputDir.exists()) {
                outputDir.mkdir();
            }

            File outputFile = new File(outputDir, fileName);

            try (InputStream is = socket.getInputStream();
                 FileOutputStream fos = new FileOutputStream(outputFile);
                 BufferedOutputStream bos = new BufferedOutputStream(fos)) {

                byte[] buffer = new byte[Constants.BUFFER_SIZE];
                int bytesRead;

                while ((bytesRead = is.read(buffer)) != -1) {
                    bos.write(buffer, 0, bytesRead);
                }

                bos.flush();
            }

            System.out.println("[TCP Client] Download completed.");

        } catch (Exception e) {
            System.err.println("[TCP Client] Error: " + e.getMessage());
        }
    }
}
