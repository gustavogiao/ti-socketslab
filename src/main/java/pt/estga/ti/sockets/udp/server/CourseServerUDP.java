package pt.estga.ti.sockets.udp.server;

import pt.estga.ti.sockets.common.Constants;
import pt.estga.ti.sockets.model.Course;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class CourseServerUDP {
    public static void main(String[] args) {
        System.out.println("[UDP Server] is listening in port" + Constants.UDP_PORT_EX4);

        Map<String, Course> courses = new HashMap<>();

        courses.put("#43243", new Course(
                "#43243",
                "Tecnologias de Integração",
                "Informática",
                20
        ));

        try(DatagramSocket socket = new DatagramSocket(Constants.UDP_PORT_EX4)){
            byte[] buffer = new byte[Constants.BUFFER_SIZE];
            DatagramPacket request = new DatagramPacket(buffer, buffer.length);

            System.out.println("[UDP Server] is waiting for course code");
            socket.receive(request);

            String courseCode = new String(
                    request.getData(),
                    0,
                    request.getLength(),
                    StandardCharsets.UTF_8
            ).trim();

            System.out.println("[UDP Server] Requested course: " + courseCode);

            String response;

            if (courses.containsKey(courseCode)) {
                response = courses.get(courseCode).toString();
            } else {
                response = "ERROR: COURSE NOT FOUND";
            }

            byte[] responseData = response.getBytes(StandardCharsets.UTF_8);

            DatagramPacket responsePacket = new DatagramPacket(
                    responseData,
                    responseData.length,
                    request.getAddress(),
                    request.getPort()
            );

            socket.send(responsePacket);
            System.out.println("[UDP Server] sent course data: " + response);
        }catch (Exception e){
            System.err.println("[UDP Server] Error: " + e.getMessage());
        }
    }
}
