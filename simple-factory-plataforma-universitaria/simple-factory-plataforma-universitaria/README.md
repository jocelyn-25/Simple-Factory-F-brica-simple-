# Simple Factory (fábrica simple) en la plataforma universitaria

Caso de uso en Java del patrón **Simple Factory**: generar la boleta de calificaciones en texto, CSV o HTML, donde una clase fábrica decide qué reporte concreto crear según el formato pedido.

## 1. Problema y caso de uso

**Problema:** La plataforma entrega boletas en varios formatos. Si cada pantalla decidiera el formato con un `if` o `switch` y creara `new ReporteCsv()` o `new ReporteHtml()`, esa decisión estaría repetida por todo el código y cada cliente quedaría atado a las clases concretas; agregar un formato obligaría a editarlos a todos.

**Caso de uso (reportes de la boleta de calificaciones):**
- `ServicioBoletas.generarBoleta(boleta, formato)` pide el reporte a `FabricaReportes` por nombre («texto», «csv» o «html»).
- La fábrica normaliza el nombre (sin importar mayúsculas ni espacios) y devuelve el producto como la interfaz `GeneradorReporte`.
- Cada reporte escapa lo necesario: comas en CSV y caracteres especiales en HTML (evita inyectar etiquetas).
- Un formato desconocido se rechaza con un mensaje que lista los formatos válidos.

## 2. Patrón aplicado

| Rol | Clase en este proyecto | Responsabilidad |
|---|---|---|
| Producto (interfaz) | `GeneradorReporte` | Contrato común: `generar(boleta)` y `extension()` |
| Productos concretos | `ReporteTexto`, `ReporteCsv`, `ReporteHtml` | Cada formato de reporte |
| Fábrica simple | `FabricaReportes` | Un `switch` decide qué producto crear; constructor privado y métodos estáticos |
| Parámetro de decisión | `TipoReporte` | Enumerado de formatos y conversión desde un nombre |
| Cliente | `ServicioBoletas` | Pide el reporte a la fábrica; no menciona clases concretas |

## 3. Decisiones de diseño clave

| Decisión | Por qué |
|---|---|
| `switch` sobre un enumerado | El compilador avisa si falta un caso al agregar un valor |
| La fábrica devuelve la interfaz | El cliente no depende de ninguna clase concreta (lo verifica una prueba con reflexión) |
| Fábrica de utilidad: constructor privado y métodos estáticos | No tiene estado: no hace falta crear objetos fábrica |
| Normalizar el nombre del formato | Aceptar « CSV » o «csv» evita errores de captura |
| Escapar en HTML y en CSV | Evita romper el formato o inyectar etiquetas con nombres como `<script>` |

## 4. Cuándo conviene Simple Factory

**Conviene cuando:**
- Hay varios productos con una interfaz común y la elección depende de un dato (formato, tipo, rol).
- Quieres centralizar la lógica de creación y desacoplar a los clientes.
- El número de variantes es pequeño y estable.

**Tiene costos cuando:**
- Agregar un producto obliga a modificar la fábrica, lo que incumple el principio abierto/cerrado.
- Si las variantes crecen mucho, conviene Factory Method o Abstract Factory.
- No es un patrón GoF: es una forma sencilla de organizar la creación.

## 5. Estructura de carpetas

```text
├── README.md                                             # este archivo
├── docs/                                                 # documentación
│   ├── uml/                                              # diagramas UML: fuente .puml y exportación PNG/SVG
│   │   ├── mermaid/                                      # fuente Mermaid usada para exportar
│   │   │   ├── diagrama_clases.mmd                       # diagrama de clases
│   │   │   └── diagrama_secuencia.mmd                    # diagrama de secuencia
│   │   ├── diagrama_clases.png                           # diagrama de clases
│   │   ├── diagrama_clases.puml                          # diagrama de clases
│   │   ├── diagrama_clases.svg                           # diagrama de clases
│   │   ├── diagrama_secuencia.png                        # diagrama de secuencia
│   │   ├── diagrama_secuencia.puml                       # diagrama de secuencia
│   │   └── diagrama_secuencia.svg                        # diagrama de secuencia
│   ├── flujo_agentico.md                                 # flujo de trabajo asistido
│   ├── infografia_patron.png                             # infografía del patrón
│   ├── infografia_patron.svg                             # fuente editable de la infografía
│   ├── resultado_pruebas.txt                             # salida real de las pruebas
│   └── salida_demostracion.txt                           # salida real de la demostración
├── scripts/                                              # compilar, probar y ejecutar
│   ├── ejecutar.bat                                      # ídem (Windows)
│   ├── ejecutar.sh                                       # compila y ejecuta la demostración (Linux/macOS)
│   ├── probar.bat                                        # ídem (Windows)
│   └── probar.sh                                         # compila y ejecuta las pruebas (Linux/macOS)
├── src/                                                  # código fuente
│   ├── main/
│   │   └── java/
│   │       └── universidad/
│   │           └── fabricasimple/                        # paquete del patrón y del caso de uso
│   │               ├── Boleta.java                       # boleta de calificaciones (record)
│   │               ├── Demostracion.java                 # programa principal ejecutable
│   │               ├── FabricaReportes.java              # fábrica simple: decide qué reporte crear
│   │               ├── GeneradorReporte.java             # interfaz común de los reportes
│   │               ├── RenglonBoleta.java                # materia con su calificación (record)
│   │               ├── ReporteCsv.java                   # producto concreto: reporte CSV
│   │               ├── ReporteHtml.java                  # producto concreto: reporte HTML
│   │               ├── ReporteTexto.java                 # producto concreto: reporte de texto
│   │               ├── ServicioBoletas.java              # cliente: pide el reporte a la fábrica
│   │               └── TipoReporte.java                  # enumerado de formatos de reporte
│   └── test/
│       └── java/
│           └── universidad/
│               └── fabricasimple/                        # paquete del patrón y del caso de uso
│                   ├── pruebas/                          # paquete del marco de pruebas
│                   │   └── marco/                        # mini marco de pruebas propio
│                   │       ├── EjecutorPruebas.java      # punto de entrada de las pruebas
│                   │       └── SuiteDePruebas.java       # mini marco de pruebas en español
│                   ├── PruebasDisenoFabricaSimple.java   # pruebas de diseño de la fábrica simple
│                   └── PruebasSimpleFactory.java         # pruebas de los reportes y de la fábrica
└── .gitignore                                            # archivos que Git ignora
```

## 6. Requisitos

- **JDK 17 o superior** (el código usa `record` y *pattern matching* de `instanceof`). Comprueba con `java -version` y `javac -version`.
- No se necesita Maven, Gradle ni JUnit: las pruebas usan un mini marco propio incluido en `src/test`.
- Linux/macOS: `bash`. Windows: `cmd` o PowerShell.

## 7. Cómo ejecutar

```bash
# Linux / macOS
bash scripts/ejecutar.sh

# Windows
scripts\ejecutar.bat
```

Sin scripts (desde la raíz del repositorio, en Linux/macOS):

```bash
mkdir -p out/main
javac -encoding UTF-8 -d out/main $(find src/main/java -name "*.java")
java -cp out/main universidad.fabricasimple.Demostracion
```

Salida esperada (`docs/salida_demostracion.txt`):

```text
=== Simple Factory: boleta de calificaciones ===
--- Formato: texto ---
BOLETA DE CALIFICACIONES
Estudiante: Ana López
  Patrones de diseño         9.5
  Bases de datos             8.0
  Cálculo, nivel 2           7.5
Promedio: 8.33
--- Formato: csv ---
estudiante,materia,calificacion
Ana López,Patrones de diseño,9.5
Ana López,Bases de datos,8.0
Ana López,"Cálculo, nivel 2",7.5
--- Formato: html ---
<h1>Boleta de calificaciones</h1>
<p>Estudiante: Ana López</p>
<table>
  <tr><td>Patrones de diseño</td><td>9.5</td></tr>
  <tr><td>Bases de datos</td><td>8.0</td></tr>
  <tr><td>Cálculo, nivel 2</td><td>7.5</td></tr>
</table>
<p>Promedio: 8.33</p>
Formato rechazado: Formato de reporte desconocido: pdf. Formatos válidos: texto, csv, html.
```

## 8. Pruebas automatizadas

```bash
# Linux / macOS
bash scripts/probar.sh

# Windows
scripts\probar.bat
```

Sin scripts (desde la raíz, Linux/macOS):

```bash
mkdir -p out/main out/test
javac -encoding UTF-8 -d out/main $(find src/main/java -name "*.java")
javac -encoding UTF-8 -cp out/main -d out/test $(find src/test/java -name "*.java")
java -cp out/main:out/test universidad.fabricasimple.pruebas.marco.EjecutorPruebas
```

El programa termina con código 0 si todas pasan y 1 si alguna falla. Resultado real (`docs/resultado_pruebas.txt`):

```text
Suite: Diseño de la fábrica simple
  [OK]    La fábrica es una clase de utilidad: constructor privado y solo métodos estáticos
  [OK]    Los métodos crear devuelven la interfaz, no una clase concreta
  [OK]    Cada valor del enumerado produce un reporte distinto (cubre todos los tipos)
  [OK]    El cliente no menciona ninguna clase de reporte concreta
  [OK]    El error de formato desconocido lista los formatos válidos

Suite: Simple Factory
  [OK]    La fábrica crea el producto correcto para cada tipo
  [OK]    Acepta el nombre del formato sin importar mayúsculas ni espacios
  [OK]    Rechaza formatos desconocidos y valores nulos
  [OK]    El reporte de texto incluye estudiante, materias y promedio
  [OK]    El reporte CSV tiene encabezado y una fila por materia
  [OK]    El CSV encierra entre comillas los textos con comas
  [OK]    El reporte HTML escapa etiquetas para evitar inyección
  [OK]    Cada formato informa su extensión
  [OK]    El servicio genera boletas sin conocer clases concretas
  [OK]    El promedio de una boleta vacía es 0

Resultado: 15 pruebas, 15 exitosas, 0 fallidas.
```

### Criterios de aceptación y pruebas que los cubren

> Estos criterios se propusieron a partir de la definición del patrón. Conviene contrastarlos con los que indique el profesor.

| # | Criterio de aceptación | Suite | Pruebas que lo verifican |
|---|---|---|---|
| 1 | La fábrica crea el producto correcto para cada tipo | `PruebasSimpleFactory`, `PruebasDisenoFabricaSimple` | Producto correcto por tipo; cada valor del enumerado produce un reporte distinto |
| 2 | El cliente solo conoce la interfaz | `PruebasDisenoFabricaSimple` | El cliente no menciona clases concretas; `crear` devuelve la interfaz |
| 3 | Los parámetros inválidos se rechazan con un mensaje claro | `PruebasSimpleFactory`, `PruebasDisenoFabricaSimple` | Formatos desconocidos y nulos; el mensaje lista los formatos válidos |
| 4 | Cada producto cumple su formato | `PruebasSimpleFactory` | Texto; CSV (encabezado, filas y comas); HTML (escape); extensiones |
| 5 | La fábrica es de utilidad (sin estado) | `PruebasDisenoFabricaSimple` | Constructor privado y solo métodos estáticos |

**¿Las pruebas realmente detectan una violación del patrón?** Se comprobó con tres "mutaciones" temporales del código (no incluidas en el repositorio):

| Mutación | Pruebas que fallan |
|---|---|
| La fábrica entrega un reporte de texto cuando se pide CSV | 7 de 15 |
| El reporte HTML deja de escapar caracteres especiales | 1 de 15 |
| El nombre del formato deja de normalizarse (espacios y mayúsculas) | 3 de 15 |

Con el código correcto pasan las 15.

## 9. UML

Fuentes PlantUML y exportaciones en [`docs/uml/`](docs/uml/).

**Diagrama de clases** (roles del patrón):

![Diagrama de clases](docs/uml/diagrama_clases.png)

**Diagrama de secuencia:**

![Diagrama de secuencia](docs/uml/diagrama_secuencia.png)

> Nota: las exportaciones PNG/SVG se generaron con Mermaid a partir de una versión equivalente de los diagramas (`docs/uml/mermaid/`).
> Para exportar desde las fuentes `.puml` con PlantUML: `plantuml -tpng docs/uml/*.puml` (o pegarlas en <https://www.plantuml.com/plantuml>).

## 10. Infografía

![Infografía de Simple Factory](docs/infografia_patron.png)

Archivo: [`docs/infografia_patron.png`](docs/infografia_patron.png) (fuente editable: [`docs/infografia_patron.svg`](docs/infografia_patron.svg)).

## 11. Flujo de trabajo asistido

El proceso de construcción con asistencia de IA, las herramientas usadas y la validación humana están en [`docs/flujo_agentico.md`](docs/flujo_agentico.md).
