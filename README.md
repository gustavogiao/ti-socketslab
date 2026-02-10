# Sockets Worksheet – Java (TCP & UDP)

This project was developed as part of the **Sockets worksheet** provided in  
`docs/sockets_worksheet1.pdf`, for the course *Technologies of Integration*.

The goal is to practice **TCP (Stream Sockets)** and **UDP (Datagram Sockets)** communication in Java.

---

## Project Structure

The project is organized using Maven and follows a clear package structure:

- `common` – shared utilities and constants
- `tcp` – TCP client and server implementations
- `udp` – UDP client and server implementations
- `model` – data objects (used in other exercises)

---

## Requirements

- Java JDK 21 or higher
- Maven
- Command Line or IntelliJ IDEA

---

## How to Run (Command Line)

First, compile the project:

```bash
mvn compile
```

### Exercise 1 – TCP (Reverse String)

#### 1. Start the TCP Server
```bash
java -cp target/classes pt.estga.ti.sockets.tcp.server.ReverseServerTCP
```

The server will start and wait for a client connection.

#### 2. Start the TCP Client (in another terminal)
```bash
java -cp target/classes pt.estga.ti.sockets.tcp.client.ReverseClientTCP
```

Enter a string when prompted.  
The server will reverse the string and send it back to the client.

---

### Exercise 1 – UDP (Reverse String)

#### 1. Start the UDP Server
```bash
java -cp target/classes pt.estga.ti.sockets.udp.server.ReverseServerUDP
```

#### 2. Start the UDP Client (in another terminal)
```bash
java -cp target/classes pt.estga.ti.sockets.udp.client.ReverseClientUDP
```

The client sends a string in a datagram packet and receives the reversed string as a response.

---

## Notes

- The server **must be started before the client**.
- TCP uses a persistent connection, while UDP uses independent datagram packets.
- Ports are defined in the `Constants` class.

---

## Author

Developed for academic purposes as part of the UC: Tecnologias de Integração Sockets worksheet.
