package co.edu.udec.bolsaempleo.domain.model;

import co.edu.udec.bolsaempleo.domain.valueobjects.CorreoElectronico;

public class Empresa {

    private final String id;
    private String nombre;
    private CorreoElectronico correo;

    public Empresa(
            String id,
            String nombre,
            CorreoElectronico correo) {

        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public CorreoElectronico getCorreo() {
        return correo;
    }
}