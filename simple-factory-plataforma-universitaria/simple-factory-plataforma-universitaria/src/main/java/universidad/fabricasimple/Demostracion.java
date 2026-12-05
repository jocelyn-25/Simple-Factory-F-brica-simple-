package universidad.fabricasimple;

import java.util.List;

/** Demostración ejecutable de Simple Factory: una boleta en tres formatos. */
public class Demostracion {

    /** Punto de entrada: ejecuta la demostración paso a paso e imprime el resultado. */
    public static void main(String[] args) {
        System.out.println("=== Simple Factory: boleta de calificaciones ===");
        Boleta boleta = new Boleta("Ana López", List.of(
                new RenglonBoleta("Patrones de diseño", 9.5),
                new RenglonBoleta("Bases de datos", 8.0),
                new RenglonBoleta("Cálculo, nivel 2", 7.5)));

        ServicioBoletas servicio = new ServicioBoletas();
        for (String formato : List.of("texto", "csv", "html")) {
            System.out.println("--- Formato: " + formato + " ---");
            System.out.print(servicio.generarBoleta(boleta, formato));
        }

        try {
            servicio.generarBoleta(boleta, "pdf");
        } catch (IllegalArgumentException e) {
            System.out.println("Formato rechazado: " + e.getMessage());
        }
    }
}
