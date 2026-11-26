package es.uclm.esi.iso2.irrigation.domain;

import es.uclm.esi.iso2.irrigation.exceptions.DatosEntradaInvalidoException;

public class RecomendadorRiego {

    public Riego recomendarRiego(int humedad, float temperatura, PrevisionLluvia prevision, int horario) {
        validarEntradas(humedad, temperatura, prevision, horario);

        Riego recomendacion = Riego.NO_REGAR;

        if (humedad < 20 && temperatura > 25 && prevision == PrevisionLluvia.NO_HAY_LLUVIA) {
            recomendacion = Riego.RIEGO_INTENSO;
        } else if (humedad >= 20 && humedad <= 40 && temperatura > 25 && prevision == PrevisionLluvia.NO_HAY_LLUVIA) {
            recomendacion = Riego.RIEGO_LIGERO;
        } else if (humedad < 40 && prevision == PrevisionLluvia.LLUVIA_INMINENTE) {
            recomendacion = Riego.NO_REGAR;
        } else if (humedad > 60 && temperatura < 5) {
            recomendacion = Riego.DRENAJE_DE_EMERGENCIA;
        } else if (horario >= 12 && horario <= 16 && humedad < 10) {
            recomendacion = Riego.RIEGO_CRITICO;
        } else if (horario >= 12 && horario <= 16) {
            recomendacion = Riego.CUALQUIER_RIEGO;
        }

        return recomendacion;
    }

    private void validarEntradas(int humedad, float temperatura, PrevisionLluvia prevision, int horario) {
        if (humedad < 0 || humedad > 100) {
            throw new DatosEntradaInvalidoException("La humedad debe estar entre 0 y 100.");
        }
        if (Float.isNaN(temperatura) || Float.isInfinite(temperatura) || temperatura < -50f || temperatura > 70f) {
            throw new DatosEntradaInvalidoException("La temperatura está fuera de un rango válido.");
        }
        if (prevision == null) {
            throw new DatosEntradaInvalidoException("La previsión de lluvia no puede ser nula.");
        }
        if (horario < 0 || horario > 23) {
            throw new DatosEntradaInvalidoException("El horario debe estar entre 0 y 23.");
        }
    }
}
