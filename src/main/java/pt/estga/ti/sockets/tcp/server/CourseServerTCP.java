package pt.estga.ti.sockets.tcp.server;

import pt.estga.ti.sockets.common.Constants;
import pt.estga.ti.sockets.model.Course;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;

public class CourseServerTCP {
    public static void main(String[] args) {
        System.out.println("[TCP Server] Starting on port: " + Constants.TCP_PORT_EX4);

        Map<String, Course> courses = new HashMap<>();
        courses.put("#43243", new Course(
                "#43243",
                "Tecnologias de Integração",
                "Informática",
                20
        ));

        try(ServerSocket serverSocket = new ServerSocket(Constants.TCP_PORT_EX4)){
            System.out.println("[TCP Server] waiting for client...");

            try(Socket socket = serverSocket.accept()){
                System.out.println("[TCP Server] Client connected: " + socket.getInetAddress());

                ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
                ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

                String courseCode = (String) in.readObject();
                System.out.println("[TCP Server] Requested course: " + courseCode);

                Course course = courses.get(courseCode);

                out.writeObject(course);
                out.flush();

                System.out.println("[TCP Server] Course data sent.");
            }
        } catch (Exception e) {
            System.err.println("[TCP Server] Error: " + e.getMessage());
        }
    }
}