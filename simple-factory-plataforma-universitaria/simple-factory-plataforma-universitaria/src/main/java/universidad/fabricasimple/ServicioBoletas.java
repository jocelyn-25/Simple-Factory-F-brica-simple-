package universidad.fabricasimple;

/**
 * Cliente de la fábrica: arma la boleta en el formato pedido sin conocer
 * ninguna clase concreta de reporte ni usar {@code new} sobre ellas.
 */
public class ServicioBoletas {

    /** Genera el contenido de la boleta en el formato indicado ("texto", "csv" o "html"). */
    public String generarBoleta(Boleta boleta, String formato) {
        GeneradorReporte generador = FabricaReportes.crear(formato);
        return generador.generar(boleta);
    }
}
