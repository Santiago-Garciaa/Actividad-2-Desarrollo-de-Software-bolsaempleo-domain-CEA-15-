package co.edu.udec.bolsaempleo.domain.factory;

import co.edu.udec.bolsaempleo.domain.model.OfertaEmpleo;
import co.edu.udec.bolsaempleo.domain.valueobjects.Salario;
import co.edu.udec.bolsaempleo.domain.valueobjects.Ubicacion;

public class OfertaEmpleoFactory {

    public static OfertaEmpleo crear(
            String id,
            String titulo,
            Salario salario,
            Ubicacion ubicacion) {

        return new OfertaEmpleo(
                id,
                titulo,
                salario,
                ubicacion);
    }
}