package es.uclm.esi.iso2.irrigation.ui;

import java.util.Scanner;

import es.uclm.esi.iso2.irrigation.domain.PrevisionLluvia;
import es.uclm.esi.iso2.irrigation.domain.RecomendadorRiego;
import es.uclm.esi.iso2.irrigation.domain.Riego;
import es.uclm.esi.iso2.irrigation.exceptions.DatosEntradaInvalidoException;

public class Main {

    public static void main(String[] args) {
        RecomendadorRiego recomendador = new RecomendadorRiego();

        try {
            if (args.length == 4) {
                int humedad = Integer.parseInt(args[0]);
                float temperatura = Float.parseFloat(args[1]);
                PrevisionLluvia prevision = PrevisionLluvia.valueOf(args[2].trim().toUpperCase());
                int horario = Integer.parseInt(args[3]);

                Riego resultado = recomendador.recomendarRiego(humedad, temperatura, prevision, horario);
                System.out.println("Recomendación: " + resultado);
                return;
            }

            try (Scanner scanner = new Scanner(System.in)) {
                System.out.print("Humedad (0-100): ");
                int humedad = Integer.parseInt(scanner.nextLine().trim());

                System.out.print("Temperatura (ºC): ");
                float temperatura = Float.parseFloat(scanner.nextLine().trim());

                System.out.print("Previsión (NO_HAY_LLUVIA, PROXIMAS_24_HORAS, LLUVIA_INMINENTE): ");
                PrevisionLluvia prevision = PrevisionLluvia.valueOf(scanner.nextLine().trim().toUpperCase());

                System.out.print("Horario (0-23): ");
                int horario = Integer.parseInt(scanner.nextLine().trim());

                Riego resultado = recomendador.recomendarRiego(humedad, temperatura, prevision, horario);
                System.out.println("Recomendación: " + resultado);
            }
        } catch (DatosEntradaInvalidoException | IllegalArgumentException ex) {
            System.err.println("Error: " + ex.getMessage());
        }
    }
}
