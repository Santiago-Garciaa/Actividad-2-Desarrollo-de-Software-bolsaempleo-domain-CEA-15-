package co.edu.udec.bolsaempleo.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import co.edu.udec.bolsaempleo.domain.valueobjects.Salario;

class SalarioTest {

    @Test
    void debeCrearSalarioValido() {

        Salario salario = new Salario(2500000);

        assertEquals(
                2500000,
                salario.valor());
    }
}