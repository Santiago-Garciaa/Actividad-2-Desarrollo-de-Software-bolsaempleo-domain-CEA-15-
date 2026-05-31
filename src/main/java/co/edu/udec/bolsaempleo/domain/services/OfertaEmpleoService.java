package co.edu.udec.bolsaempleo.domain.services;

import co.edu.udec.bolsaempleo.domain.model.OfertaEmpleo;

public class OfertaEmpleoService {

    public boolean validarPublicacion(OfertaEmpleo oferta) {

        return oferta != null
                && oferta.getTitulo() != null
                && !oferta.getTitulo().isBlank();
    }
}