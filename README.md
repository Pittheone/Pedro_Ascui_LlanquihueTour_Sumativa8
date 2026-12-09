# LlanquihueTourApp

## Descripción
Sistema de gestión de la agencia de turismo **Llanquihue Tour**. En esta versión (Semana 8) se amplía el proyecto para registrar **guías**, **vehículos** y **colaboradores externos** desde una interfaz gráfica básica (`JOptionPane`), y mostrar un resumen de todos los registros.

El sistema integra una interfaz de comportamiento común, herencia, polimorfismo con `instanceof` y una colección genérica.

## Conceptos aplicados
| Concepto | Dónde se aplica |
|---|---|
| **Interfaz** | `Registrable`, con el método `mostrarResumen()` |
| **Herencia** | `RecursoAgencia` (superclase) → `Guia`, `Vehiculo`, `ColaboradorExterno` |
| **Polimorfismo** | Cada subclase sobrescribe `mostrarResumen()` con su propio mensaje |
| **Colección genérica** | `ArrayList<Registrable>` en `GestorEntidades` |
| **instanceof** | `GestorEntidades.generarResumen()` aplica lógica distinta según la clase del objeto |
| **Interfaz gráfica** | Menú con `JOptionPane` en la clase `Main` |

## Estructura del proyecto
```
src/
├── model/
│   ├── Registrable.java          (interfaz)
│   ├── RecursoAgencia.java       (superclase abstracta)
│   ├── Guia.java
│   ├── Vehiculo.java
│   └── ColaboradorExterno.java
├── data/
│   └── GestorEntidades.java      (colección y lógica con instanceof)
└── ui/
    └── Main.java                 (interfaz gráfica y clase principal)
```

## Clases e interfaces
| Nombre | Tipo | Descripción |
|---|---|---|
| `Registrable` | Interfaz | Declara `mostrarResumen()`, el contrato común de las entidades |
| `RecursoAgencia` | Clase abstracta | Superclase que implementa `Registrable` y guarda el `nombre` |
| `Guia` | Subclase | Agrega la `especialidad` del guía |
| `Vehiculo` | Subclase | Agrega el `modelo` y la `capacidad` de pasajeros |
| `ColaboradorExterno` | Subclase | Agrega la `empresa` del proveedor |
| `GestorEntidades` | Clase de datos | Guarda los objetos en un `ArrayList<Registrable>` y genera el resumen usando `instanceof` |
| `Main` | Clase principal | Menú gráfico para registrar entidades y ver el resumen |

## Lógica con `instanceof`
Al generar el resumen, `GestorEntidades` recorre la colección y diferencia cada objeto por su tipo:
- **Guía:** muestra la especialidad asignada.
- **Vehículo:** clasifica como *Minibús grupal* (15 pasajeros o más) o *Transporte privado*.
- **Colaborador externo:** muestra la empresa proveedora.

Al final se indica el total de registros de cada tipo.

## Cómo ejecutar
1. Abrir el proyecto en **NetBeans** (o cualquier IDE para Java).
2. Ejecutar la clase principal `ui.Main`.
3. En el menú elegir qué registrar: **Guía**, **Vehículo** o **Colaborador externo**, e ingresar los datos solicitados.
4. Elegir **Ver resumen** para visualizar todos los registros.
5. Elegir **Salir** para cerrar el programa.

> El sistema valida que los campos no estén vacíos y que la capacidad del vehículo sea un número mayor a 0.

## Requisitos
- Java JDK 8 o superior.

## Autor
Pedro Ascui  
Duoc UC – Desarrollo Orientado a Objetos I (Semana 8)
