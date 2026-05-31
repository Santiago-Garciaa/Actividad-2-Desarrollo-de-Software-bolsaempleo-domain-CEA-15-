package co.edu.udec.bolsaempleo.domain.model;

import co.edu.udec.bolsaempleo.domain.enums.EstadoOferta;
import co.edu.udec.bolsaempleo.domain.exceptions.OfertaEmpleoException;
import co.edu.udec.bolsaempleo.domain.valueobjects.Salario;
import co.edu.udec.bolsaempleo.domain.valueobjects.Ubicacion;

public class OfertaEmpleo {

    private final String id;
    private String titulo;
    private Salario salario;
    private Ubicacion ubicacion;
    private EstadoOferta estado;

    public OfertaEmpleo(
            String id,
            String titulo,
            Salario salario,
            Ubicacion ubicacion) {

        if (titulo == null || titulo.isBlank()) {
            throw new OfertaEmpleoException(
                    "El título de la oferta es obligatorio");
        }

        this.id = id;
        this.titulo = titulo;
        this.salario = salario;
        this.ubicacion = ubicacion;
        this.estado = EstadoOferta.BORRADOR;
    }

    public void publicar() {
        this.estado = EstadoOferta.PUBLICADA;
    }

    public String getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public Salario getSalario() {
        return salario;
    }

    public Ubicacion getUbicacion() {
        return ubicacion;
    }

    public EstadoOferta getEstado() {
        return estado;
    }
}