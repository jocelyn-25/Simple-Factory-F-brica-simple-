package universidad.fabricasimple;

/**
 * Una materia con su calificación dentro de una boleta.
 *
 * @param materia      nombre de la materia
 * @param calificacion calificación de 0 a 10
 */
public record RenglonBoleta(String materia, double calificacion) { }
