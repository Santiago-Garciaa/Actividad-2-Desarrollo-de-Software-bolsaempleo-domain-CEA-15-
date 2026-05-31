package co.edu.udec.bolsaempleo.domain.events;

import java.time.Instant;

public record OfertaPublicadaEvent(
        String ofertaId,
        Instant fecha) {
}