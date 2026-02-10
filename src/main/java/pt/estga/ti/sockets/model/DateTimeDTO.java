package pt.estga.ti.sockets.model;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public record DateTimeDTO (LocalDateTime dateTime) implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    public String formatted() {
        return dateTime.format(
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")
        );
    }

    @Override
    public String toString() {
        return formatted();
    }

}
