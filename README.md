#  FluxioAir - Sistema de Gestión de Aerolínea

Proyecto desarrollado en Java para resolver el parcial-taller de polimorfismo práctico de la asignatura **Programación II**, basado en el sistema de gestión de aerolínea FluxioAir.

##  Descripción

El sistema permite gestionar de forma eficiente en consola:
- Pasajeros.
- Vuelos nacionales e internacionales.
- Reservas de boletos.
- Consultas y reportes básicos.

## Funcionalidades implementadas

- Registro de pasajeros.
- Creación y gestión de vuelos.
- Reservas de asientos en vuelos específicos.
- Cancelación de reservas con devolución de asientos.
- Consultas por código de reserva y por pasajero.

## Requerimientos técnicos aplicados

Este proyecto toma como base el enunciado del parcial FluxioAir y demuestra el uso de:
- **Polimorfismo:** Implementado en el cálculo de precios mediante la jerarquía de vuelos.
- **Manejo de Excepciones:** Uso de `try`, `catch`, `finally` y `throw` para validar reglas de negocio.
- **Arquitectura de Software:** Estructuración del proyecto por capas (`entities`, `repositories`, `services`, `Main`).
- **POO:** Uso de herencia, clases abstractas y encapsulamiento.

##  Integrantes

- Carlos Eduardo Camelo Montaño
- Esteban Mejía

##  Ejecución

1. Clonar el repositorio.
2. Abrir el proyecto en **IntelliJ IDEA** (o cualquier IDE compatible con Java).
3. Ejecutar la clase `Main.java` ubicada en el paquete raíz/src.

##  Tecnologías usadas

- Java
- IntelliJ IDEA
- Git / GitHub
