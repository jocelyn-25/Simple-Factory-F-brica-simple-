package universidad.fabricasimple;

import java.util.Locale;

/** Producto concreto: reporte CSV para abrir en una hoja de cálculo. */
public class ReporteCsv implements GeneradorReporte {

    @Override
    public String generar(Boleta boleta) {
        StringBuilder csv = new StringBuilder("estudiante,materia,calificacion\n");
        for (RenglonBoleta renglon : boleta.renglones()) {
            csv.append(escapar(boleta.estudiante())).append(',')
               .append(escapar(renglon.materia())).append(',')
               .append(String.format(Locale.ROOT, "%.1f", renglon.calificacion())).append('\n');
        }
        return csv.toString();
    }

    /** Si el texto contiene comas o comillas se encierra entre comillas (regla del formato CSV). */
    private String escapar(String texto) {
        if (texto.contains(",") || texto.contains("\"")) {
            return "\"" + texto.replace("\"", "\"\"") + "\"";
        }
        return texto;
    }

    @Override
    public String extension() { return "csv"; }
}
