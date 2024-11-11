# Plan de Pruebas

## 1. Introducción

Este documento describe el plan de pruebas para el proyecto **[Nombre del Proyecto]** desarrollado en el marco de la asignatura **Diseño y Pruebas 1** por el grupo **LX-XY**. El objetivo del plan de pruebas es garantizar que el software desarrollado cumple con los requisitos especificados en las historias de usuario y que se han realizado las pruebas necesarias para validar su funcionamiento.

## 2. Alcance

El alcance de este plan de pruebas incluye:

- Pruebas unitarias.
  - Pruebas unitarias de backend incluyendo pruebas servicios o repositorios
  - Pruebas unitarias de frontend: pruebas de las funciones javascript creadas en frontend.
  - Pruebas unitarias de interfaz de usuario. Usan la interfaz de  usuario de nuestros componentes frontend.
- Pruebas de integración.  En nuestro caso principalmente son pruebas de controladores.

## 3. Estrategia de Pruebas

### 3.1 Tipos de Pruebas

#### 3.1.1 Pruebas Unitarias
Las pruebas unitarias se realizarán para verificar el correcto funcionamiento de los componentes individuales del software. Se utilizarán herramientas de automatización de pruebas como **JUnit** en background y .

#### 3.1.2 Pruebas de Integración
Las pruebas de integración se enfocarán en evaluar la interacción entre los distintos módulos o componentes del sistema, nosotros las realizaremos a nivel de API, probando nuestros controladores Spring.

## 4. Herramientas y Entorno de Pruebas

### 4.1 Herramientas
- **Maven**: Gestión de dependencias y ejecución de las pruebas.
- **JUnit**: Framework de pruebas unitarias.
- **Jacoco**: Generación de informes de cobertura de código.
- **Jest**: Framework para pruebas unitarias en javascript.
- **React-test**: Liberaría para la creación de pruebas unitarias de componentes React.

### 4.2 Entorno de Pruebas
Las pruebas se ejecutarán en el entorno de desarrollo y, eventualmente, en el entorno de pruebas del servidor de integración continua.

## 5. Planificación de Pruebas

### 5.1 Cobertura de Pruebas

El informe de cobertura de pruebas se puede consultar [aquí](
https://html-preview.github.io/?url=https://raw.githubusercontent.com/gii-is-DP1/group-project-seed/main/target/site/jacoco/index.html).

### 5.2 Matriz de Trazabilidad

| Historia de Usuario | Prueba | Descripción | Estado |Tipo |
|---------------------|--------|-------------|--------|--------|
| HU-(ISSUE#33): Crear partida | [UTB-1:shouldCreateMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que la partida ha sido creada. | Implementada | Unitaria en backend |
| HU-(ISSUE#33): Crear partida | [UTB-2:shouldSaveMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que la partida creada ha sido guardada en la base de datos. | Implementada | Unitaria en backend |
| HU-(ISSUE#35): Eliminar partida | [UTB-3:shouldDeleteMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que la partida ha sido eliminada. | Implementada | Unitaria en backend |
| HU-(ISSUE#35): Eliminar partida | [UTB-4:shouldDeleteMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que la partida ha sido eliminada. | Implementada | Unitaria en backend |
| HU-(ISSUE#36): Expulsar a otro jugador | [UTB-5:deletePlayerFromMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Asegura que un jugador ha sido expulsado de una partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#36): Expulsar a otro jugador | [UTB-6:shouldNotDeleteOtherPlayerFromNotFoundMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Asegura que un jugador no ha sido expulsado de una partida que no existe. | Implementada | Unitaria en backend |
| HU-(ISSUE#36): Expulsar a otro jugador | [UTB-7:shouldNotDeleteOtherNotFoundPlayerFromMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Asegura que un jugador no ha sido expulsado de una partida en la que ese jugador no forma parte. | Implementada | Unitaria en backend |
| HU-(ISSUE#36): Expulsar a otro jugador | [UTB-8:shouldDeletePlayerFromMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Asegura que un jugador ha sido expulsado de una partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#38): Visualizar partidas activas en el momento | [UTB-9:shouldFindWaiting](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que una partida se encuentra esperando a jugadores. | Implementada | Unitaria en backend |
| HU-(ISSUE#39): Salir de la partida | [UTB-10:shouldDeleteOwnPlayerFromMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Asegura que el jugador ha salido de la partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#44): Controlar partidas | [UTB-11:shouldFindAll](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que se muestran todas las partidas. | Implementada | Unitaria en backend |
| HU-(ISSUE#44): Controlar partidas | [UTB-12:shouldFindAll](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que se muestran todas las partidas. | Implementada | Unitaria en backend |
| HU-(ISSUE#44): Controlar partidas | [UTB-13:shouldFindStarted](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que se muestran todas las partidas empezadas. | Implementada | Unitaria en backend |

### 5.3 Matriz de Trazabilidad entre Pruebas e Historias de Usuario

| Prueba             | HU-(IISUE#33) | HU-(ISSUE#34) | HU-(ISSUE#35) | HU-(ISSUE#36) | HU-(ISSUE#37) | HU-(ISSUE#38) | HU-(ISSUE#39) | HU-(ISSUE#44) |
|--------------------|-------|-------|-------|-------|-------|------|------|------|
| UTB-1:shouldCreateMatch                           | X|  |  |  |  |  |  |  |
| UTB-2:shouldSaveMatch                             | X|  |  |  |  |  |  |  |
| UTB-3:shouldDeleteMatch                           |  |  | X|  |  |  |  |  |
| UTB-4:shouldDeleteMatch                           |  |  | X|  |  |  |  |  |
| UTB-5:deletePlayerFromMatch                       |  |  |  | X|  |  |  |  |
| UTB-6:shouldNotDeleteOtherPlayerFromNotFoundMatch |  |  |  | X|  |  |  |  |
| UTB-7:shouldNotDeleteOtherNotFoundPlayerFromMatch |  |  |  | X|  |  |  |  |
| UTB-8:shouldDeletePlayerFromMatch                 |  |  |  | X|  |  |  |  |
| UTB-9:shouldFindWaiting                           |  |  |  |  |  | X|  |  |
| UTB-10:shouldDeleteOwnPlayerFromMatch             |  |  |  |  |  |  | X|  |
| UTB-11:shouldFindAll                              |  |  |  |  |  |  |  | X|
| UTB-12:shouldFindAll                              |  |  |  |  |  |  |  | X|
| UTB-13:shouldFindStarted                          |  |  |  |  |  |  |  | X|



## 6. Criterios de Aceptación

- Todas las pruebas unitarias deben pasar con éxito antes de la entrega final del proyecto.
- La cobertura de código debe ser al menos del 70%.
- No debe haber fallos críticos en las pruebas de integración y en la funcionalidad.

## 7. Conclusión

Este plan de pruebas establece la estructura y los criterios para asegurar la calidad del software desarrollado. Es responsabilidad del equipo de desarrollo y pruebas seguir este plan para garantizar la entrega de un producto funcional y libre de errores.
