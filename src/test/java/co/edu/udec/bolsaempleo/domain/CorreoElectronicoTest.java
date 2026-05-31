package co.edu.udec.bolsaempleo.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import co.edu.udec.bolsaempleo.domain.valueobjects.CorreoElectronico;

class CorreoElectronicoTest {

    @Test
    void debeCrearCorreoValido() {

        CorreoElectronico correo =
                new CorreoElectronico("usuario@gmail.com");

        assertEquals(
                "usuario@gmail.com",
                correo.valor());
    }
}