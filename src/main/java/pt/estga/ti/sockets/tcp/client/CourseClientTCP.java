package pt.estga.ti.sockets.tcp.client;

import pt.estga.ti.sockets.common.Constants;
import pt.estga.ti.sockets.model.Course;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Scanner;

public class CourseClientTCP {

    public static void main(String[] args) {

        try (Socket socket = new Socket(Constants.HOST, Constants.TCP_PORT_EX4);
             Scanner sc = new Scanner(System.in)) {

            ObjectOutputStream out =
                    new ObjectOutputStream(socket.getOutputStream());
            out.flush();
            ObjectInputStream in =
                    new ObjectInputStream(socket.getInputStream());

            System.out.print("[TCP Client] Enter course code: ");
            String courseCode = sc.nextLine();

            out.writeObject(courseCode);
            out.flush();

            Course course = (Course) in.readObject();

            if (course == null) {
                System.out.println("[TCP Client] Course not found.");
            } else {
                System.out.println("\n[TCP Client] Course information:");
                System.out.println(course);
            }

        } catch (Exception e) {
            System.err.println("[TCP Client] Error: " + e.getMessage());
        }
    }
}
