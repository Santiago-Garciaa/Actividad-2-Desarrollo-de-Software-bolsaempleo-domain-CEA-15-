package co.edu.udec.bolsaempleo.domain.valueobjects;

public record CorreoElectronico(String valor) {

    public CorreoElectronico {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(
                    "El correo electrónico no puede estar vacío");
        }

        if (!valor.contains("@")) {
            throw new IllegalArgumentException(
                    "El correo electrónico no es válido");
        }
    }
}