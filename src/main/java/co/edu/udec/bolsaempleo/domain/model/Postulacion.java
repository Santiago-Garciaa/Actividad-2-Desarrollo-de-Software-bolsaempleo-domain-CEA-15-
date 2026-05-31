package co.edu.udec.bolsaempleo.domain.model;

import java.time.LocalDate;

public class Postulacion {

    private final String id;
    private final String candidatoId;
    private final String ofertaId;
    private final LocalDate fechaPostulacion;

    public Postulacion(
            String id,
            String candidatoId,
            String ofertaId) {

        this.id = id;
        this.candidatoId = candidatoId;
        this.ofertaId = ofertaId;
        this.fechaPostulacion = LocalDate.now();
    }

    public String getId() {
        return id;
    }

    public String getCandidatoId() {
        return candidatoId;
    }

    public String getOfertaId() {
        return ofertaId;
    }

    public LocalDate getFechaPostulacion() {
        return fechaPostulacion;
    }
}