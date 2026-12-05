package universidad.fabricasimple;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashSet;
import java.util.Set;
import universidad.fabricasimple.pruebas.marco.SuiteDePruebas;

/**
 * Criterios de diseño: la fábrica concentra la decisión, devuelve la interfaz, cubre todos los tipos
 * del enumerado y el cliente nunca menciona una clase concreta.
 */
public class PruebasDisenoFabricaSimple extends SuiteDePruebas {

    @Override
    public String nombreSuite() { return "Diseño de la fábrica simple"; }

    @Override
    protected void definirPruebas() {

        prueba("La fábrica es una clase de utilidad: constructor privado y solo métodos estáticos", () -> {
            for (Constructor<?> constructor : FabricaReportes.class.getDeclaredConstructors()) {
                afirmar(Modifier.isPrivate(constructor.getModifiers()), "Constructor privado");
            }
            for (Method metodo : FabricaReportes.class.getDeclaredMethods()) {
                afirmar(Modifier.isStatic(metodo.getModifiers()), "El método " + metodo.getName() + " debe ser estático");
            }
        });

        prueba("Los métodos crear devuelven la interfaz, no una clase concreta", () -> {
            for (Method metodo : FabricaReportes.class.getDeclaredMethods()) {
                if (metodo.getName().equals("crear")) {
                    afirmarIgual(GeneradorReporte.class, metodo.getReturnType(), "Tipo de retorno de crear");
                }
            }
        });

        prueba("Cada valor del enumerado produce un reporte distinto (cubre todos los tipos)", () -> {
            Set<Class<?>> clases = new HashSet<>();
            for (TipoReporte tipo : TipoReporte.values()) {
                GeneradorReporte reporte = FabricaReportes.crear(tipo);
                afirmar(reporte != null, "La fábrica no devolvió nada para " + tipo);
                clases.add(reporte.getClass());
            }
            afirmarIgual(TipoReporte.values().length, clases.size(), "Un producto distinto por cada tipo");
        });

        prueba("El cliente no menciona ninguna clase de reporte concreta", () -> {
            Set<Class<?>> concretas = Set.of(ReporteTexto.class, ReporteCsv.class, ReporteHtml.class);
            for (Method metodo : ServicioBoletas.class.getDeclaredMethods()) {
                afirmar(!concretas.contains(metodo.getReturnType()), "Retorno concreto en " + metodo.getName());
                for (Class<?> parametro : metodo.getParameterTypes()) {
                    afirmar(!concretas.contains(parametro), "Parámetro concreto en " + metodo.getName());
                }
            }
            afirmarIgual(0, ServicioBoletas.class.getDeclaredFields().length, "Sin campos: no guarda clases concretas");
        });

        prueba("El error de formato desconocido lista los formatos válidos", () -> {
            try {
                FabricaReportes.crear("pdf");
                afirmar(false, "Debía lanzar excepción");
            } catch (IllegalArgumentException e) {
                afirmar(e.getMessage().contains("csv") && e.getMessage().contains("html"), "El mensaje orienta al usuario");
            }
        });
    }
}
