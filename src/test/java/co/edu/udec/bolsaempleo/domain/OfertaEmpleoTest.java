package co.edu.udec.bolsaempleo.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import co.edu.udec.bolsaempleo.domain.enums.EstadoOferta;
import co.edu.udec.bolsaempleo.domain.model.OfertaEmpleo;
import co.edu.udec.bolsaempleo.domain.valueobjects.Salario;
import co.edu.udec.bolsaempleo.domain.valueobjects.Ubicacion;

class OfertaEmpleoTest {

    @Test
    void debePublicarOferta() {

        OfertaEmpleo oferta =
                new OfertaEmpleo(
                        "1",
                        "Desarrollador Java",
                        new Salario(3000000),
                        new Ubicacion("Santa Marta"));

        oferta.publicar();

        assertEquals(
                EstadoOferta.PUBLICADA,
                oferta.getEstado());
    }
}