package universidad.fabricasimple;

/** Producto común: cualquier formato de reporte sabe generar su texto y decir su extensión. */
public interface GeneradorReporte {

    /** Genera el contenido del reporte para la boleta recibida. */
    String generar(Boleta boleta);

    /** Extensión de archivo recomendada, sin punto (por ejemplo "csv"). */
    String extension();
}
