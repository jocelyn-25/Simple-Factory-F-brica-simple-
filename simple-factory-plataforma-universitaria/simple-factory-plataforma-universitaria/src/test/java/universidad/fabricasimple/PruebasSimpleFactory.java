package universidad.fabricasimple;

import java.util.List;
import universidad.fabricasimple.pruebas.marco.SuiteDePruebas;

/** Pruebas de Simple Factory: tipo de producto creado, contenido de cada formato y manejo de errores. */
public class PruebasSimpleFactory extends SuiteDePruebas {

    @Override
    public String nombreSuite() { return "Simple Factory"; }

    /** Boleta de ejemplo con dos materias (promedio 8.0). */
    private Boleta boletaEjemplo() {
        return new Boleta("Ana López", List.of(
                new RenglonBoleta("Patrones", 9.0),
                new RenglonBoleta("Bases de datos", 7.0)));
    }

    @Override
    protected void definirPruebas() {

        prueba("La fábrica crea el producto correcto para cada tipo", () -> {
            afirmar(FabricaReportes.crear(TipoReporte.TEXTO) instanceof ReporteTexto, "TEXTO -> ReporteTexto");
            afirmar(FabricaReportes.crear(TipoReporte.CSV) instanceof ReporteCsv, "CSV -> ReporteCsv");
            afirmar(FabricaReportes.crear(TipoReporte.HTML) instanceof ReporteHtml, "HTML -> ReporteHtml");
        });

        prueba("Acepta el nombre del formato sin importar mayúsculas ni espacios", () -> {
            afirmar(FabricaReportes.crear(" CsV ") instanceof ReporteCsv, "' CsV ' -> ReporteCsv");
            afirmar(FabricaReportes.crear("html") instanceof ReporteHtml, "'html' -> ReporteHtml");
        });

        prueba("Rechaza formatos desconocidos y valores nulos", () -> {
            afirmarLanza(IllegalArgumentException.class, () -> FabricaReportes.crear("pdf"), "Formato pdf");
            afirmarLanza(IllegalArgumentException.class, () -> FabricaReportes.crear((String) null), "Texto nulo");
            afirmarLanza(IllegalArgumentException.class, () -> FabricaReportes.crear((TipoReporte) null), "Tipo nulo");
        });

        prueba("El reporte de texto incluye estudiante, materias y promedio", () -> {
            String texto = FabricaReportes.crear(TipoReporte.TEXTO).generar(boletaEjemplo());
            afirmar(texto.contains("Estudiante: Ana López"), "Debe mostrar al estudiante");
            afirmar(texto.contains("Patrones"), "Debe mostrar las materias");
            afirmar(texto.contains("Promedio: 8.00"), "Debe mostrar el promedio");
        });

        prueba("El reporte CSV tiene encabezado y una fila por materia", () -> {
            String csv = FabricaReportes.crear(TipoReporte.CSV).generar(boletaEjemplo());
            String[] lineas = csv.strip().split("\n");
            afirmarIgual(3, lineas.length, "Encabezado + 2 filas");
            afirmarIgual("estudiante,materia,calificacion", lineas[0], "Encabezado");
            afirmarIgual("Ana López,Patrones,9.0", lineas[1], "Primera fila");
        });

        prueba("El CSV encierra entre comillas los textos con comas", () -> {
            Boleta boleta = new Boleta("Pérez, Juan", List.of(new RenglonBoleta("Cálculo, nivel 2", 8.0)));
            String csv = FabricaReportes.crear(TipoReporte.CSV).generar(boleta);
            afirmar(csv.contains("\"Pérez, Juan\",\"Cálculo, nivel 2\",8.0"), "Debe escapar las comas");
        });

        prueba("El reporte HTML escapa etiquetas para evitar inyección", () -> {
            Boleta boleta = new Boleta("<script>alert(1)</script>", List.of(new RenglonBoleta("Patrones", 9.0)));
            String html = FabricaReportes.crear(TipoReporte.HTML).generar(boleta);
            afirmar(!html.contains("<script>"), "No debe quedar la etiqueta script sin escapar");
            afirmar(html.contains("&lt;script&gt;"), "Debe aparecer escapada");
        });

        prueba("Cada formato informa su extensión", () -> {
            afirmarIgual("txt", FabricaReportes.crear("texto").extension(), "Extensión de texto");
            afirmarIgual("csv", FabricaReportes.crear("csv").extension(), "Extensión de csv");
            afirmarIgual("html", FabricaReportes.crear("html").extension(), "Extensión de html");
        });

        prueba("El servicio genera boletas sin conocer clases concretas", () -> {
            String salida = new ServicioBoletas().generarBoleta(boletaEjemplo(), "csv");
            afirmar(salida.startsWith("estudiante,materia,calificacion"), "Debe usar el formato CSV");
        });

        prueba("El promedio de una boleta vacía es 0", () ->
                afirmarIgual(0.0, new Boleta("Nadie", List.of()).promedio(), "Promedio sin materias"));
    }
}
