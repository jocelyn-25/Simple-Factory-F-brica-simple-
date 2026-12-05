package universidad.fabricasimple;

import java.util.Locale;

/** Producto concreto: reporte HTML para publicar en el portal del estudiante. */
public class ReporteHtml implements GeneradorReporte {

    @Override
    public String generar(Boleta boleta) {
        StringBuilder html = new StringBuilder("<h1>Boleta de calificaciones</h1>\n");
        html.append("<p>Estudiante: ").append(escapar(boleta.estudiante())).append("</p>\n<table>\n");
        for (RenglonBoleta renglon : boleta.renglones()) {
            html.append("  <tr><td>").append(escapar(renglon.materia())).append("</td><td>")
                .append(String.format(Locale.ROOT, "%.1f", renglon.calificacion())).append("</td></tr>\n");
        }
        html.append("</table>\n<p>Promedio: ")
            .append(String.format(Locale.ROOT, "%.2f", boleta.promedio())).append("</p>\n");
        return html.toString();
    }

    /** Escapa los caracteres especiales de HTML para evitar que un nombre inyecte etiquetas. */
    private String escapar(String texto) {
        return texto.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }

    @Override
    public String extension() { return "html"; }
}
