package universidad.fabricasimple;

import java.util.Locale;

/** Producto concreto: reporte en texto plano, pensado para imprimir en consola. */
public class ReporteTexto implements GeneradorReporte {

    @Override
    public String generar(Boleta boleta) {
        StringBuilder texto = new StringBuilder("BOLETA DE CALIFICACIONES\n");
        texto.append("Estudiante: ").append(boleta.estudiante()).append('\n');
        for (RenglonBoleta renglon : boleta.renglones()) {
            // Locale.ROOT garantiza punto decimal sin importar el idioma del equipo.
            texto.append(String.format(Locale.ROOT, "  %-25s %4.1f%n", renglon.materia(), renglon.calificacion()));
        }
        texto.append(String.format(Locale.ROOT, "Promedio: %.2f%n", boleta.promedio()));
        return texto.toString();
    }

    @Override
    public String extension() { return "txt"; }
}
