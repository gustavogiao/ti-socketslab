# Sockets Worksheet – Java (TCP & UDP)

This project was developed as part of the **Sockets worksheet** provided in  
`docs/sockets_worksheet1.pdf`, for the course *Technologies of Integration*.

The main goal is to practice **TCP (Stream Sockets)** and **UDP (Datagram Sockets)** communication in Java through a set of progressive exercises.

---

## Project Structure

The project is organized using Maven and follows a clear and modular package structure:

- `pt.estga.ti.sockets.common`  
  Shared constants and utility classes.

- `pt.estga.ti.sockets.model`  
  Data models used for data transfer (e.g. `Course`).

- `pt.estga.ti.sockets.tcp`  
  TCP client and server implementations.

- `pt.estga.ti.sockets.udp`  
  UDP client and server implementations.

---

## Requirements

- Java JDK **21 or higher**
- Maven
- Command Line (bash / PowerShell) or IntelliJ IDEA

---

## Build Project

Compile the project using Maven:

```bash
mvn compile
```

---

## Exercise 1 – Reverse String

### TCP Version

```bash
java -cp target/classes pt.estga.ti.sockets.tcp.server.ReverseServerTCP
java -cp target/classes pt.estga.ti.sockets.tcp.client.ReverseClientTCP
```

---

### UDP Version

```bash
java -cp target/classes pt.estga.ti.sockets.udp.server.ReverseServerUDP
java -cp target/classes pt.estga.ti.sockets.udp.client.ReverseClientUDP
```

---

## Exercise 2 – Date and Time

### TCP Version

```bash
java -cp target/classes pt.estga.ti.sockets.tcp.server.DateTimeServerTCP
java -cp target/classes pt.estga.ti.sockets.tcp.client.DateTimeClientTCP
```

---

### UDP Version

```bash
java -cp target/classes pt.estga.ti.sockets.udp.server.DateTimeServerUDP
java -cp target/classes pt.estga.ti.sockets.udp.client.DateTimeClientUDP
```

---

## Exercise 3 – File Download

### TCP Version

```bash
java -cp target/classes pt.estga.ti.sockets.tcp.server.DownloadFileServerTCP
java -cp target/classes pt.estga.ti.sockets.tcp.client.DownloadFileClientTCP
```

---

### UDP Version

```bash
java -cp target/classes pt.estga.ti.sockets.udp.server.DownloadFileServerUDP
java -cp target/classes pt.estga.ti.sockets.udp.client.DownloadFileClientUDP
```

---

## Exercise 4 – Course Information

### TCP Version

```bash
java -cp target/classes pt.estga.ti.sockets.tcp.server.CourseServerTCP
java -cp target/classes pt.estga.ti.sockets.tcp.client.CourseClientTCP
```

---

### UDP Version

```bash
java -cp target/classes pt.estga.ti.sockets.udp.server.CourseServerUDP
java -cp target/classes pt.estga.ti.sockets.udp.client.CourseClientUDP
```

---

## Important Notes

- The server must always be started before the client.
- TCP guarantees delivery and ordering of data.
- UDP is faster but does not guarantee delivery.
- Ports and paths are defined in the `Constants` class.

---

## Author

Developed for academic purposes as part of the course  
**Tecnologias de Integração** — Sockets Worksheet.
