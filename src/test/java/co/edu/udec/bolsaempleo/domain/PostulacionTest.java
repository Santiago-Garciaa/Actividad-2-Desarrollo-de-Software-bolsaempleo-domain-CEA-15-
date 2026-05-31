package co.edu.udec.bolsaempleo.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import co.edu.udec.bolsaempleo.domain.model.Postulacion;

class PostulacionTest {

    @Test
    void debeCrearPostulacion() {

        Postulacion postulacion =
                new Postulacion(
                        "1",
                        "C001",
                        "O001");

        assertEquals(
                "C001",
                postulacion.getCandidatoId());

        assertEquals(
                "O001",
                postulacion.getOfertaId());
    }
}