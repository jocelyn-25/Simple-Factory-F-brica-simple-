package universidad.fabricasimple;

import java.util.List;

/**
 * Boleta de calificaciones de un estudiante: los datos que cualquier formato de reporte necesita.
 *
 * @param estudiante nombre del estudiante
 * @param renglones  materias con su calificación
 */
public record Boleta(String estudiante, List<RenglonBoleta> renglones) {

    /** Copia defensiva de la lista para que la boleta sea inmutable. */
    public Boleta {
        renglones = List.copyOf(renglones);
    }

    /** Promedio de las calificaciones; 0 si la boleta no tiene materias. */
    public double promedio() {
        return renglones.stream().mapToDouble(RenglonBoleta::calificacion).average().orElse(0);
    }
}
