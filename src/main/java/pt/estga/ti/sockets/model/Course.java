package pt.estga.ti.sockets.model;

import java.io.Serializable;

public record Course(
        String code,
        String name,
        String scientificArea,
        int numberOfStudents
) implements Serializable {

    @Override
    public String toString() {
        return """
               Course Code: %s
               Name: %s
               Scientific Area: %s
               Number of Students: %d
               """.formatted(code, name, scientificArea, numberOfStudents);
    }

}
