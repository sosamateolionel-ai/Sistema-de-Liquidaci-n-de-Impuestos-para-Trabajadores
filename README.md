# Sistema de Liquidación de Impuestos para Trabajadores

## Descripción

Este proyecto consiste en desarrollar un sistema de liquidación de impuestos para diferentes categorías de trabajadores, utilizando programación orientada a objetos en Java.

El sistema permite calcular los impuestos correspondientes a empleados en relación de dependencia, trabajadores autónomos y directores de empresa. Cada categoría aplica una fórmula de cálculo diferente mediante la sobrescritura de métodos abstractos.

Además, el estudio contable procesa una nómina de trabajadores, calcula sus ingresos netos y alícuotas efectivas, y genera un resumen financiero con la recaudación total y el detalle por categoría.

## Funcionamiento del programa

1. Se crea una lista de trabajadores utilizando `List<Trabajador>`.
2. Se agregan cinco trabajadores de distintas categorías.
3. Se instancia un estudio contable llamado "Estudio Contable Delta".
4. El estudio recorre la nómina y calcula el impuesto correspondiente a cada trabajador.
5. Se muestran los ingresos mensuales, impuestos, ingresos netos, alícuotas efectivas y reglas aplicadas.
6. Se acumulan los ingresos y los impuestos de todos los trabajadores.
7. Se registra la recaudación correspondiente a cada categoría.
8. Finalmente, se muestra un resumen financiero con los resultados generales.

## Clases principales

### `Trabajador.java`

Clase abstracta que representa la estructura general de un trabajador.

Contiene:
- Nombre.
- CUIL.

Define métodos abstractos para calcular el impuesto, obtener el ingreso mensual, identificar la categoría y describir la regla aplicada.

También implementa métodos comunes:
- `calcularIngresoNeto()`: resta el impuesto al ingreso mensual.
- `calcularAlicuotaEfectiva()`: calcula el porcentaje que representa el impuesto sobre el ingreso.
- `dinero()`: permite formatear importes monetarios.
- `toString()`: devuelve los datos identificatorios del trabajador.

### `EmpleadoRelacionDependencia.java`

Representa a un trabajador que recibe un salario bruto mensual.

Su fórmula de liquidación contempla:
- 17% de aportes y retenciones sobre el salario bruto.
- 15% adicional sobre el importe que supera los $1.500.000.

### `Autonomo.java`

Representa a un trabajador autónomo que factura mensualmente y posee gastos deducibles.

Su impuesto se calcula aplicando un 25% sobre la base imponible, obtenida mediante la resta de los gastos deducibles a la facturación mensual.

La base imponible nunca puede ser negativa, gracias a la utilización de `Math.max()`.

### `DirectorEmpresa.java`

Representa a un director de empresa que recibe honorarios mensuales y posee un cargo específico.

Aplica una alícuota progresiva:
- 25% sobre los primeros $3.000.000.
- 35% sobre el importe que supera ese límite.

También sobrescribe `toString()` para incorporar el cargo del director a su información identificatoria.

### `EstudioContable.java`

Administra el procesamiento de las liquidaciones de impuestos.

Sus responsabilidades son:
- Procesar una lista de trabajadores.
- Calcular los impuestos de cada trabajador.
- Mostrar los resultados individuales.
- Acumular los ingresos y los impuestos.
- Contabilizar la cantidad de trabajadores procesados.
- Registrar la recaudación por categoría mediante un `LinkedHashMap`.
- Generar un resumen financiero general.

### `Main.java`

Contiene el método principal del programa.

Crea una nómina con cinco trabajadores, instancia el estudio contable y ejecuta el procesamiento de las liquidaciones. Finalmente, solicita la generación del resumen financiero.

## Resultados esperados

El programa procesa cinco trabajadores con las siguientes liquidaciones:

| Trabajador | Categoría | Ingreso mensual | Impuesto |
|---|---|---:|---:|
| Laura Gómez | Relación de dependencia | $1.200.000,00 | $204.000,00 |
| Carlos Pérez | Relación de dependencia | $2.000.000,00 | $415.000,00 |
| Marta Díaz | Autónomo | $1.800.000,00 | $300.000,00 |
| Julián Torres | Autónomo | $500.000,00 | $0,00 |
| Ricardo Sosa | Director | $5.000.000,00 | $1.450.000,00 |

**Resumen financiero esperado:**

| Concepto | Resultado |
|---|---:|
| Trabajadores procesados | 5 |
| Ingresos mensuales totales | $10.500.000,00 |
| Recaudación total de impuestos | $2.369.000,00 |
| Ingreso neto total | $8.131.000,00 |
| Alícuota efectiva global | 22,56% |

**Recaudación por categoría:**

| Categoría | Recaudación |
|---|---:|
| Relación de dependencia | $619.000,00 |
| Autónomo | $300.000,00 |
| Director | $1.450.000,00 |

## Conceptos de programación aplicados

- **Abstracción:** utilización de una clase abstracta para definir la estructura general de los trabajadores.
- **Herencia:** las clases concretas heredan los atributos y métodos de `Trabajador`.
- **Polimorfismo:** el estudio contable procesa diferentes tipos de trabajadores mediante referencias de tipo `Trabajador`.
- **Métodos abstractos:** definición de comportamientos que deben implementar las subclases.
- **Sobrescritura (`@Override`):** cada categoría implementa sus propias fórmulas de liquidación.
- **Encapsulamiento:** utilización de atributos privados y métodos de acceso.
- **Colecciones:** almacenamiento de trabajadores mediante `ArrayList` y `List`.
- **Mapas:** utilización de `LinkedHashMap` para organizar la recaudación por categoría.
- **Expresiones lambda:** uso de `Double::sum` para acumular importes.
- **Métodos de instancia:** reutilización de cálculos comunes definidos en la clase abstracta.
- **Constantes (`static final`):** definición de alícuotas y límites de los tramos impositivos.

## Tecnologías utilizadas

- Lenguaje: Java.
- Entorno de desarrollo: IntelliJ IDEA.
- Colecciones: `ArrayList`, `List`, `Map` y `LinkedHashMap`.
- Programación Orientada a Objetos.

## Ejecución del proyecto

<img width="864" height="767" alt="image" src="https://github.com/user-attachments/assets/92657542-7314-4ea3-ad98-6ce1c46a80be" />

## Estructura del proyecto

```text
LiquidacionImpuestos/
│
├── Trabajador.java
├── EmpleadoRelacionDependencia.java
├── Autonomo.java
├── DirectorEmpresa.java
├── EstudioContable.java
├── Main.java
│
└── README.md
```

## Objetivo del ejercicio

Aplicar los conceptos de abstracción, herencia y polimorfismo mediante el desarrollo de un sistema de liquidación de impuestos que permita representar diferentes categorías de trabajadores, implementar fórmulas de cálculo específicas y generar estadísticas financieras utilizando colecciones de Java.

## Autor

Desarrollado por **Mateo Lionel Sosa**.
