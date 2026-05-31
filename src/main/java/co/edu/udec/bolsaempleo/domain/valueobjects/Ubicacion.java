package co.edu.udec.bolsaempleo.domain.valueobjects;

public record Ubicacion(String ciudad) {

    public Ubicacion {
        if (ciudad == null || ciudad.isBlank()) {
            throw new IllegalArgumentException(
                    "La ubicación no puede estar vacía");
        }
    }
}