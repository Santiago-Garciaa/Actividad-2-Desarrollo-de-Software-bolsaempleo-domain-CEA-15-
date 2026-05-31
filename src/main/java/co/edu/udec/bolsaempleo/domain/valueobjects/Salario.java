package co.edu.udec.bolsaempleo.domain.valueobjects;

public record Salario(double valor) {

    public Salario {
        if (valor <= 0) {
            throw new IllegalArgumentException(
                    "El salario debe ser mayor que cero");
        }
    }
}