package pt.estga.ti.sockets.tcp.client;

import pt.estga.ti.sockets.common.Constants;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Scanner;

public class ReverseClientTCP {

    public static void main(String[] args) {
        try(Socket socket = new Socket(Constants.HOST, Constants.TCP_PORT_EX1);
                Scanner sc = new Scanner(System.in)) {

                ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
                out.flush();
                ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
                System.out.println("[TCP Client] Connected to server at " + Constants.HOST + ":" + Constants.TCP_PORT_EX1);

                System.out.print("[TCP Client] Enter a string to reverse: ");
                String msg = sc.nextLine();

                out.writeObject(msg);
                out.flush();

                String response = (String) in.readObject();
                System.out.println("[TCP Client] Reversed string from server: " + response);
        } catch (IOException e) {
            System.err.println("[TCP Client] IOException: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.err.println("[TCP Client] ClassNotFoundException: " + e.getMessage());
        }
    }
}
