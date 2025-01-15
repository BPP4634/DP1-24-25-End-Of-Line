# Plan de Pruebas

## 1. Introducción

Este documento describe el plan de pruebas para el proyecto **End Of Line** desarrollado en el marco de la asignatura **Diseño y Pruebas 1** por el grupo **L2-03**. El objetivo del plan de pruebas es garantizar que el software desarrollado cumple con los requisitos especificados en las historias de usuario y que se han realizado las pruebas necesarias para validar su funcionamiento.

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
| HU-(ISSUE#33): Crear partida | [UTB-1:shouldNotCreateMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | No se crea partida si el usuario no está logueado. | Implementada | Unitaria en backend |
| HU-(ISSUE#33): Crear partida | [UTB-1:shouldNotCreateMatchIfAlreadyInAMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | No se crea partida si el usuario ya está en una partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#33): Crear partida | [UTB-2:shouldSaveMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que la partida creada ha sido guardada en la base de datos. | Implementada | Unitaria en backend |
| HU-(ISSUE#33): Crear partida | [UTB-9:shouldInitializeMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que una partida se crea correctamente. | Implementada | Unitaria en backend |
| HU-(ISSUE#33): Crear partida | [UTB-9:shouldNotInitializeMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que una partida en cooperativo no puede crearse con mínimo 3 jugadores como máximo de jugadores. | Implementada | Unitaria en backend |
| HU-(ISSUE#35): Eliminar partida | [UTB-3:shouldDeleteMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que la partida ha sido eliminada. | Implementada | Unitaria en backend |
| HU-(ISSUE#35): Eliminar partida | [UTB-4:shouldDeleteMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que la partida ha sido eliminada. | Implementada | Unitaria en backend |
| HU-(ISSUE#279): Entrar en partida | [UTB-5:shouldAddNewPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Asegura que un jugador ha sido añadido a una partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#279): Entrar en partida | [UTB-5:shouldAddNewPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Asegura que un jugador ha sido añadido a una partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#279): Entrar en partida | [UTB-5:shouldNotAddNewPlayerNotAllowed](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Asegura que un jugador no pueda obligar a otro jugador a entrar en una partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#279): Entrar en partida | [UTB-5:shouldNotAddNewPlayerNotFound](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Asegura que un jugador no pueda añadir a un jugador inexistente. | Implementada | Unitaria en backend |
| HU-(ISSUE#279): Entrar en partida | [UTB-5:shouldNotAddNewPlayerToNotWaitingMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Asegura que un jugador no puede añadirse a una partida si esta no está en estado "WAITING" (esperando a que se unan jugadores). | Implementada | Unitaria en backend |
| HU-(ISSUE#279): Entrar en partida | [UTB-5:shouldNotAddNewPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Asegura que un jugador no puede añadirse a una partida si ya está en una. | Implementada | Unitaria en backend |
| HU-(ISSUE#36): Expulsar a otro jugador | [UTB-5:deletePlayerFromMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Asegura que un jugador ha sido expulsado de una partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#36): Expulsar a otro jugador | [UTB-5:shouldRemovePlayerFromMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Asegura que un jugador ya no esta en una partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#36): Expulsar a otro jugador | [UTB-5:shouldRemovePlayerFromStartedMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Asegura que un jugador pierde si sale de una partida empezada. | Implementada | Unitaria en backend |
| HU-(ISSUE#36): Expulsar a otro jugador | [UTB-6:shouldNotDeleteOtherPlayerFromNotFoundMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Asegura que un jugador no ha sido expulsado de una partida que no existe. | Implementada | Unitaria en backend |
| HU-(ISSUE#36): Expulsar a otro jugador | [UTB-7:shouldNotDeleteOtherNotFoundPlayerFromMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Asegura que un jugador no ha sido expulsado de una partida en la que ese jugador no forma parte. | Implementada | Unitaria en backend |
| HU-(ISSUE#36): Expulsar a otro jugador | [UTB-5:shouldNotRemovePlayerFromMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Asegura que un jugador no es expulsado de una partida por alguien que no sea el creador. | Implementada | Unitaria en backend |
| HU-(ISSUE#38): Visualizar partidas activas en el momento | [UTB-9:shouldFindWaiting](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que una partida se encuentra esperando a jugadores. | Implementada | Unitaria en backend |
| HU-(ISSUE#38): Visualizar partidas activas en el momento | [UTB-9:shouldFindWatchable](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que una partida se encuentra visualizable para los espectadores. | Implementada | Unitaria en backend |
| HU-(ISSUE#278): Filtración de partidas | [UTB-9:shouldFindAllByFilter](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que se encuentran las partidas del filtro especificado. | Implementada | Unitaria en backend |
| HU-(ISSUE#281): Visualizar partida actual | [UTB-9:shouldFindMatchById](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que una partida se encuentra a partir de su id. | Implementada | Unitaria en backend |
| HU-(ISSUE#281): Visualizar partida actual | [UTB-9:shouldFindMatchById](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que una partida se encuentra a partir de su id. | Implementada | Unitaria en backend |
| HU-(ISSUE#281): Visualizar partida actual | [UTB-9:shouldReturnNotFoundMatchById](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que no se encuentra ninguna partida si el id especificado no se corresponde con el id de ninguna. | Implementada | Unitaria en backend |
| HU-(ISSUE#281): Visualizar partida actual | [UTB-9:shouldNotFindMatchById](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que no se encuentra ninguna partida si el id especificado no se corresponde con el id de ninguna. | Implementada | Unitaria en backend |
| HU-(ISSUE#37): Visualizar partidas jugadas | [UTB-9:shouldFindMatchesOfUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que se encuentran las partidas del jugador especificado. | Implementada | Unitaria en backend |
| HU-(ISSUE#281): Visualizar partida actual | [UTB-9:shouldFindCurrentMatchOfPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que se encuentra la partida en la que está el jugador actualmente. | Implementada | Unitaria en backend |
| HU-(ISSUE#281): Visualizar partida actual | [UTB-9:shouldNotCurrentMatchOfPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que, si el jugador no está jugando, no se encuentra ninguna partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#37): Visualizar partidas jugadas | [UTB-9:shouldFindMatchesOfUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que se encuentran las partidas del jugador especificado. | Implementada | Unitaria en backend |
| HU-(ISSUE#38): Visualizar partidas activas en el momento | [UTB-9:shouldSpectateMatchBeingAdmin](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que puedes ser espectador de una partida siendo admin. | Implementada | Unitaria en backend |
| HU-(ISSUE#38): Visualizar partidas activas en el momento | [UTB-9:shouldSpectateMatchBeingPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que puedes ser espectador de una partida de la cual formas parte. | Implementada | Unitaria en backend |
| HU-(ISSUE#38): Visualizar partidas activas en el momento | [UTB-9:shouldSpectateMatchBeingFriend](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que puedes ser espectador de una partida de la cual eres amigo de todos los jugadores. | Implementada | Unitaria en backend |
| HU-(ISSUE#38): Visualizar partidas activas en el momento | [UTB-9:shouldNotSpectateMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que no puedes ser espectador de una partida si no tienes permiso para ello. | Implementada | Unitaria en backend |
| HU-(ISSUE#38): Visualizar partidas activas en el momento | [UTB-9:shouldCheckUserCanBeInMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que se comprueba correctamente si un usuario puede estar visualizando una partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#38): Visualizar partidas activas en el momento | [UTB-9:shouldUpdateNewTurn](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que ocurre correctamente el cambio de turno. | Implementada | Unitaria en backend |
| HU-(ISSUE#39): Salir de la partida | [UTB-10:shouldKickPlayerFromMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Asegura que el creador ha echado a otro jugador de la partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#39): Salir de la partida | [UTB-10:shouldDeleteOwnPlayerFromMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Asegura que el jugador ha salido de la partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#34): Iniciar una partida | [UTB-9:shouldStartMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que una partida se inicia correctamente. | Implementada | Unitaria en backend |
| HU-(ISSUE#34): Iniciar una partida | [UTB-9:shouldStartMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/IsolatedCardServiceTests.java) | Verifica que una partida se inicia correctamente. | Implementada | Unitaria en backend |
| HU-(ISSUE#34): Iniciar una partida | [UTB-9:shouldNotStartMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que una partida no puede iniciarse si no existe ni si no eres el creador de esta. | Implementada | Unitaria en backend |
| HU-(ISSUE#34): Iniciar una partida | [UTB-9:shouldNotStartIncompleteMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que una partida no puede iniciarse con mínimo 2 jugadores. | Implementada | Unitaria en backend |
| HU-(ISSUE#34): Iniciar una partida | [UTB-9:shouldNotStartIncompleteCooperativeMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que una partida en cooperativo no puede iniciarse con mínimo 3 jugadores. | Implementada | Unitaria en backend |
| HU-(ISSUE#34): Iniciar una partida | [UTB-9:shouldNotStartStartedMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que una partida no puede iniciarse si ya ha empezado. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-11:shouldFindAllCardsPlacedOfMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/CardRepositoryTests.java) | Verifica que se obtienen todas las cartas de una partida determinada. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-11:shouldFindAllCardsNotPlacedOfMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/CardRepositoryTests.java) | Asegura que se obtienen todas las cartas no colocadas de una partida determinada. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-11:shouldFindAllCardsPlacedOfPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/CardRepositoryTests.java) | Verifica que se obtienen todas las cartas colocadas de un jugador y partida determinados. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-11:shouldFindAllCardsNotPlacedOfPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/CardRepositoryTests.java) | Verifica que se obtienen todas las cartas no colocadas de un jugador y partida determinados. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-11:shouldFindNumberOfCardsNotPlacedOfPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/CardRepositoryTests.java) | Asegura que se obtiene el número de cartas no colocadas de un jugador y partida determinados. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-11:shouldGetLastCardPlaced](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Verifica que se obtiene la última carta colocada. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-12:shouldPenultimateCardPlaced](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Verifica que se obtiene la penúltima carta colocada. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-13:shouldGetAllPlacedCardsOfMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Verifica que se obtienen todas las cartas colocadas en una determinada partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-14:shouldGetAllNotPlacedCardsOfMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Verifica que se obtienen todas las cartas no colocadas en una determinada partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-15:shouldGetAllPlacedCardsOfPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Verifica que se obtienen todas las cartas colocadas en una partida determinada y por un jugador determinado. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-16:shouldGetAllNotPlacedCardsOfPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Verifica que se obtienen todas las cartas no colocadas en una partida determinada y por un jugador determinado. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-16:shouldGetAllCardsOfPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Verifica que se obtienen todas las cartas colocadas o no de un jugador determinado. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-16:shouldSaveCard](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Verifica que las cartas de un jugador se guardan | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-22:shouldValidateTurn](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Asegura que un turno es válido. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-23:shouldChargeHand](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Valida que una mano ha sido cargada correctamente por nuevas cartas. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-24:shouldCreateInitialHandCard](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Valida que a cada jugador se le ha creado una nueva carta inicial al principio de la partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-25:shouldCreateNewCard](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Valida que se ha creado una nueva carta. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-28:shouldCreateInitialCards](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Asegura que se crean las cartas iniciales colocadas ya en el tablero al principio de una partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#291): Cambiar mano inicial de cartas | [UTB-28:shouldChangeFirstCards](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Asegura que se han cambiado las cartas de la mano inicial. | Implementada | Unitaria en backend |
| HU-(ISSUE#291): Cambiar mano inicial de cartas | [UTB-28:shouldNotChangeFirstCardsTwice](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Valida que no es posible cambiar las cartas de la mano inicial más de una vez. | Implementada | Unitaria en backend |
| HU-(ISSUE#291): Cambiar mano inicial de cartas | [UTB-28:shouldNotChangeFirstCards](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Valida que solo se puede cambiar las cartas de la mano inicial en la primera ronda de la partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-17:shouldNotValidateTurnBecauseYouPlacedMoreCardsThanAllowed](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Asegura que un turno no es válido si el jugador ha colocado más cratas de las que están permitidas en un determinado número de ronda de la partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-18:shouldNotValidateTurnBecauseYouDoNotOwnTheseCards](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Asegura que un turno no es válido si el jugador ha colocado cartas que no le pertenecen. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-19:shouldNotValidateTurn](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Asegura que un turno no es válido si el jugador ha colocado cartas que no son correctas para validar una jugada. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-20:shouldNotValidateTurnBecauseYouHaveNotPlacedEnoughCards](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Asegura que un turno no es válido si el jugador ha colocado menos cartas que las que corresponden. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-21:shouldNotValidateTurnBecauseCardsDoNotExist](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Asegura que un turno no es válido si el jugador ha colocado cartas que estaban previamente en su mano. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-26:shouldGetImpossiblePositions](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Valida que se obtienen las posiciones imposibles en las que una carta no puede ser colocada. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-27:shouldGetImpossiblePositionsCooperative](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Valida que se obtienen las posiciones imposibles en las que una carta no puede ser colocada en una partida en modo Cooperativo. | Implementada | Unitaria en backend |
| HU-(ISSUE#44): Controlar partidas | [UTB-29:shouldFindAll](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que se muestran todas las partidas. | Implementada | Unitaria en backend |
| HU-(ISSUE#44): Controlar partidas | [UTB-30:shouldFindAll](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que se muestran todas las partidas. | Implementada | Unitaria en backend |
| HU-(ISSUE#44): Controlar partidas | [UTB-31:shouldFindStarted](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que se muestran todas las partidas empezadas. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-32:searchAllCardsInHandOfMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/CardControllerTests.java) | Valida que se devuelven todas las cartas no colocadas de una partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-33:searchAllCardsPlacedOfMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/CardControllerTests.java) | Valida que se devuelven todas las cartas colocadas de una partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-34:searchAllCardsInHandOfPlayerInMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/CardControllerTests.java) | Valida que se devuelven todas las cartas no colocadas de un jugador en una partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-35:searchAllCardsPlacedOfPlayerInMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/CardControllerTests.java) | Valida que se devuelven todas las cartas no colocadas de un jugador en una partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#291): Cambiar mano inicial de cartas | [UTB-35:shouldChangeFirstCards](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/CardControllerTests.java) | Valida que las cartas de la mano inicial se han cambiado. | Implementada | Unitaria en backend |
| HU-(ISSUE#291): Cambiar mano inicial de cartas | [UTB-35:shouldNotChangeFirstCardsOfOtherUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/CardControllerTests.java) | Valida que un usuario no puede cambiar las cartas de mano inicial de otro usuario. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-36:makeValidTurn](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/CardControllerTests.java) | Valida que se puedan enviar cartas válidas para su colocación | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-37:makeInvalidTurnNoPrivileges](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/CardControllerTests.java) | Valida que no se pueden colocar cartas en un turno si intentas hacerte pasar por otro jugador | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-38:makeInvalidTurnBadTurn](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/CardControllerTests.java) | Valida que no se pueden colocar cartas en un turno si no eres el jugador al cual le toca | Implementada | Unitaria en backend |
| HU-(ISSUE#276): Chatear en la partida | [UTB-38:shouldGetAllCommentsOfMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/comment/IsolatedCommentServiceTests.java) | Verifica que se obtienen todos los comentarios de una partida determinada | Implementada | Unitaria en backend |
| HU-(ISSUE#276): Chatear en la partida | [UTB-38:shouldAddComment](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/comment/IsolatedCommentServiceTests.java) | Valida se ha guardado un nuevo comentario, asociado a un usuario y partida determinados | Implementada | Unitaria en backend |
| HU-(ISSUE#276): Chatear en la partida | [UTB-38:shouldGetAllCommentsOfMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/comment/CommentControllerTests.java) | Verifica que se obtienen todos los comentarios de una partida determinada | Implementada | Unitaria en backend |
| HU-(ISSUE#276): Chatear en la partida | [UTB-38:shouldAddComment](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/comment/CommentControllerTests.java) | Valida se ha añadido un nuevo comentario, asociado a un usuario y partida determinados | Implementada | Unitaria en backend |
| HU-(ISSUE#276): Chatear en la partida | [UTB-38:shouldNotAddComment](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/comment/CommentControllerTests.java) | Asegura que un usuario no puede añadir un comentario en nombre de otro usuario. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-39:shouldSaveState](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateServiceTests.java) | Verifica que los estados de un jugador se guardan | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-40:shouldStartTurnOfPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateServiceTests.java) | Verifica que el turno de un jugador empieza | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-40:shouldNotStartTurnOfPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateServiceTests.java) | Verifica que el turno de un jugador no empieza si no está en esa partida | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-41:shouldSaveServiceOfPlayerInMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateServiceTests.java) | Verifica que guarda el turno de un jugador| Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-42:shouldGetTurnOfPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateServiceTests.java) | Verifica que existe el turno de un jugador en una partida| Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-43:shouldNotGetTurnOfPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateServiceTests.java) | Verifica que NO existe el turno de un jugador en una partida| Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-11:shouldOrderPlayersForRoundNumberGreaterThanOne](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Asegura que se ordena la lista de jugadores para la primera ronda de juego. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-11:shouldOrderPlayersForInitialRound](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Asegura que se ordena la lista de jugadores para rondas posteriores a la primera. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-11:shouldFinishMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que se termina la partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-11:shouldFinishMatchWithNoWinners](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que se termina la partida sin ganadores en caso de empate. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-11:shouldFinishMatchInCooperative](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que si se termina la partida en cooperativo gana todo el equipo. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-11:shouldFinishMatchInCooperativeWithOneWinner](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que si se termina la partida en cooperativo pero el compañero del ganador se salió, solo al ganador se le anota como ganador. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-11:shouldFinishMatchInCooperativeWithNoWinners](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que si se termina la partida en cooperativo sin ganadores en caso de empate. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-11:shouldFinishMatchInCooperative](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que si se termina la partida en cooperativo gana todo el equipo. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-11:shouldMarkLoserFromMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que cuando un jugador pierde se le anota correctamente como perdedor. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-11:shouldNotMarkLoserFromMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que cuando un jugador ya había perdido no se le vuelve a anotar como perdedor. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-11:shouldMarkLoserFromMatchExited](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que cuando un jugador se sale de una partida iniciada se le anota correctamente como perdedor. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-11:shouldCheckGameOver](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que se comprueba correctamente si los jugadores han perdido o no. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-11:shouldCheckFinishMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que se comprueba correctamente si una partida podría terminar o no. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-11:shouldCheckPossiblePositions](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que se comprueba correctamente si un jugador está encerrado no. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-11:shouldCheckPossiblePositionsForCooperative](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que se comprueba correctamente si un jugador está encerrado no en el modo cooperativo. | Implementada | Unitaria en backend |
| HU-(ISSUE#43): Usar energías | [UTB-44:shouldValidateSelectedEnergy](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateServiceTests.java) | Verifica que se puede seleccionar la energía| Implementada | Unitaria en backend |
| HU-(ISSUE#43): Usar energías | [UTB-44:shouldValidateSelectedEnergyIfBrake](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateServiceTests.java) | Verifica que se puede seleccionar la energía (concretamente frenazo) | Implementada | Unitaria en backend |
| HU-(ISSUE#43): Usar energías | [UTB-45:shouldNotValidateSelectedEnergy](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateServiceTests.java) | Verifica que NO se puede seleccionar la energía| Implementada | Unitaria en backend |
| HU-(ISSUE#43): Usar energías | [UTB-46:shouldFindStateOfPlayerInMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateServiceTests.java) | Verifica que se puede encontrar el estado de un jugador en una partida| Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar energías | [UTB-47:shouldNotFindStateOfPlayerInMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateServiceTests.java) | Verifica que NO se puede encontrar el estado de un jugador en una partida| Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar energías | [UTB-48:shouldUseEnergy](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateControllerTest.java) | Verifica que se puede usar una energía| Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar energías | [UTB-48:shouldNotUseEnergyNotTheUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateControllerTest.java) | Verifica que no se puede usar una energía si el usuario no tiene permisos | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar energías | [UTB-48:shouldNotUseEnergyBeforeRoundTwo](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateControllerTest.java) | Verifica que no se puede usar energía si se está en la ronda 2 o anterior | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar energías | [UTB-48:shouldNotUseEnergyOutOfTurn](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateControllerTest.java) | Verifica que no se puede usar energía si no es el turno del jugador | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar energías | [UTB-48:shouldNotUseEnergyNotEnoughEnergy](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateControllerTest.java) | Verifica que no se puede usar energía si no quedan puntos de energía | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar energías | [UTB-48:shouldNotUseEnergyTwoTimes](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateControllerTest.java) | Verifica que no se puede usar energía si en el mismo turno ya ha usado energía | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar energías | [UTB-48:shouldNotUseEnergyNonExistentEnergy](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateControllerTest.java) | Verifica que no se puede usar un tipo de energía que no se encuentre entre los del juego | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar energías | [UTB-48:shouldNotUseEnergyReverseNorJumpTeammate](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateControllerTest.java) | Verifica que no se puede usar marcha atrás ni salto de compañero si no es posible | Implementada | Unitaria en backend |
| HU-(ISSUE#40): Ver tiempo restante del turno | [UTB-48:checkTimeHasPassed](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java.java) | Verifica que si un jugador se pasa del tiempo de turno pierde| Implementada | Unitaria en backend |
| HU-(ISSUE#40): Ver tiempo restante del turno | [UTB-48:checkTimeHasBarelyPassed](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java.java) | Verifica que si un jugador no se pasa del tiempo de turno no pierde| Implementada | Unitaria en backend |
| HU-(ISSUE#203): Edición del perfil personal | [UTB-49:shouldUpdateOwnUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que un usuario ha podido actualizar su propia información personal | Implementada | Unitaria en backend |
| HU-(ISSUE#203): Edición del perfil personal | [UTB-49:shouldNotUpdateUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que un usuario no puede actualizar la información de otro usuario | Implementada | Unitaria en backend |
| HU-(ISSUE#203): Edición del perfil personal | [UTB-49:shouldReturnBadRequestToUpdateUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que un usuario determinado no puede actualizar su nombre de usuario con uno ya existente en el sistema | Implementada | Unitaria en backend |
| HU-(ISSUE#305): Registrar usuario | [UTB-49:shouldRegisterUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/auth/AuthControllerTests.java) | Verifica que se ha registrado un usuario | Implementada | Unitaria en backend |
| HU-(ISSUE#305): Registrar usuario | [UTB-49:shouldNotRegisterUserWithExistingUsername](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/auth/AuthControllerTests.java) | Verifica que un usuario determinado no puede registrarse con un nombre de usuario ya existente en el sistema | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldFindAll](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que se obtienen todos los usuarios | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldFindUserByUsername](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que se obtiene un usuario por su nombre de usuario | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldNotFindUserByUsername](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que no se obtiene un usuario por su nombre de usuario | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldFindUserById](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que se obtiene un usuario por su identificador  | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldNotFindUserById](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que no se obtiene un usuario por su identificador  | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldFindAllByAuthority](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que se obtienen usuarios por su autoridadad  | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldNotFindAllByAuthority](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que no se obtienen usuarios por su autoridadad   | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldFindCurrentUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserServiceTests.java) | Asegura que se obtiene el usuario actualmente identificado | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldNotFindCorrectCurrentUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserServiceTests.java) | Asegura que no se encuentra el usuario actualmente identificado | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldNotFindAuthenticated](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserServiceTests.java) | Asegura que no se obtiene el usuario actualmente identificado | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldFindAllUsers](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserServiceTests.java) | Verifica que obtienen todos los usuarios | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldFindAllUsersByPage](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserServiceTests.java) | Verifica que obtienen todos los usuarios con paginación | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldFindUsersByUsername](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserServiceTests.java) | Verifica que obtiene un usuario por su nombre de usuario | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldFindSingleUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserServiceTests.java) | Verifica que obtiene un usuario por su identificador | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldNotFindSingleUserWithBadID](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserServiceTests.java) | Verifica que no se obtiene un usuario dado un identificador incorrecto | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldExistUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserServiceTests.java) | Verifica que un usuario determinado existe dado su nombre de usuario | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldNotExistUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserServiceTests.java) | Verifica que un usuario determinado no existe dado su nombre de usuario | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldUpdateUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que un usuario determinado puede actualizar su información correctamente | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldNotUpdateUserWithAnExistingUsername](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que un usuario determinado no puede actualizar su nombre de usuario con uno ya existente en el sistema | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldInsertUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserServiceTests.java) | Verifica que se puede crear un nuevo usuario correctamente | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldDeleteUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserServiceTests.java) | Verifica que se puede borrar un usuario correctamente | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldCreateAdminUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/auth/AuthServiceTests.java) | Verifica que se crea un usuario administrador | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldCreatePlayerUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/auth/AuthServiceTests.java) | Verifica que se crea un usuario jugador | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldFindAll](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que un usuario administrador puede obtener todos los usuarios del sistema | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldFindAllWithAuthority](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que un usuario administrador puede obtener todos los usuarios del sistema por autoridad | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldNotFindAllWithAuthority](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que un usuario no  administrador puede obtener todos los usuarios del sistema por autoridad | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldFindAllAuths](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Asegura que se pueden obtener una lista de todas las autoridades del sistema | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldReturnUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Asegura que un usuario administrador puede obtener la información de cualquier usuario | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldReturnOwnUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Asegura que un usuario puede obtener la propia información de su usuario | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldNotReturnUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Asegura que un usuario jugador no puede obtener la información de otro usuario | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldCreateUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Asegura que un usuario administrador puede crear un nuevo usuario | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldNotCreateUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Asegura que un usuario jugador no puede crear un nuevo usuario | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldUpdateUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Asegura que un usuario administrador puede actualizar la información de cualquier usuario | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldReturnNotFoundUpdateUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Asegura que no se puede actualizar la información de un usuario que no existe en el sistema | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldDeleteOtherUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que un usuario administrador puede borrar a otro usuario | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldNotDeleteOtherUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que un usuario no administrador no puede borrar a otro usuario | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldNotDeleteLoggedUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que un usuario administrador no puede borrarse a sí mismo | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-49:shouldReturnNotFoundDeleteUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que un usuario administrador no puede borrarse a un usuario que no existe en el sistema | Implementada | Unitaria en backend |
| HU-(ISSUE#286): Iniciar sesión | [UTB-49:shouldFindByName](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/AuthoritiesRepositoryTests.java) | Verifica que el sistema encuentra por nombre una autoridad determinada | Implementada | Unitaria en backend |
| HU-(ISSUE#286): Iniciar sesión | [UTB-49:shouldNotFindByName](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/AuthoritiesRepositoryTests.java) | Verifica que el sistema no encuentra por nombre una autoridad determinada | Implementada | Unitaria en backend |
| HU-(ISSUE#286): Iniciar sesión | [UTB-49:shouldFindAllAuthorities](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/AuthoritiesServiceTests.java) | Verifica que se obtienen todas las autoridades | Implementada | Unitaria en backend |
| HU-(ISSUE#286): Iniciar sesión | [UTB-49:shouldFindAuthoritiesByAuthority](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/AuthoritiesServiceTests.java) | Asegura que se encuentra una autoridad por su nombre | Implementada | Unitaria en backend |
| HU-(ISSUE#286): Iniciar sesión | [UTB-49:shouldNotFindAuthoritiesByIncorrectAuthority](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/AuthoritiesServiceTests.java) | Asegura que no se encuentra una autoridad por su nombre | Implementada | Unitaria en backend |
| HU-(ISSUE#286): Iniciar sesión | [UTB-49:shouldAuthenticateUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/auth/AuthControllerTests.java) | Verifica que un usuario ha podido iniciar sesión | Implementada | Unitaria en backend |
| HU-(ISSUE#286): Iniciar sesión | [UTB-49:shouldValidateToken](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/auth/AuthControllerTests.java) | Asegura que el token del usuario es válido | Implementada | Unitaria en backend |
| HU-(ISSUE#286): Iniciar sesión | [UTB-49:shouldNotValidateToken](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/auth/AuthControllerTests.java) | Verifica que el token del usuario no es válido | Implementada | Unitaria en backend |
| HU-(ISSUE#287): Cerrar sesión | [UTB-49:shouldLogOutUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/auth/AuthControllerTests.java) | Asegura que un usuario ha podido cerrar sesión exitosamente | Implementada | Unitaria en backend |
| HU-(ISSUE#287): Cerrar sesión | [UTB-49:shouldNotLogOutUserOtherThanYours](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/auth/AuthControllerTests.java) | Asegura que un usuario no puede cerrar la sesión de otro usuario | Implementada | Unitaria en backend |

#### 5.2.1 Matriz de trazabilidad del módulo social

| Historia de Usuario | Prueba | Descripción | Estado |Tipo |
|---------------------|--------|-------------|--------|--------|
| HU-(ISSUE#204): Enviar solicitud de amistad | [UTB-2:shouldAddFriendRequest](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que se ha enviado una solicitud de amistad. | Implementada | Unitaria en backend |
| HU-(ISSUE#204): Enviar solicitud de amistad | [UTB-4:shouldNotAddFriendRequest](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que no se puede enviar una solitud de amistad a un usuario con que ya eres amigo. | Implementada | Unitaria en backend |
| HU-(ISSUE#204): Enviar solicitud de amistad | [UTB-4:shouldNotSendFriendRequestToSelf](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que no se puede enviar una solitud de amistad a uno mismo. | Implementada | Unitaria en backend |
| HU-(ISSUE#204): Enviar solicitud de amistad | [UTB-4:shouldCreateFriendRequest](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que se ha enviado una solicitud de amistad. | Implementada | Unitaria en backend |
| HU-(ISSUE#204): Enviar solicitud de amistad | [UTB-4:shouldNotCreateFriendRequest](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que un usuario no puede enviar invitaciones de amistad por otro. | Implementada | Unitaria en backend |
| HU-(ISSUE#205): Gestionar invitaciones de amistad | [UTB-5:shouldFindAllFriendRequests](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que se obtienen todas las invitaciones de amistad. | Implementada | Unitaria en backend |
| HU-(ISSUE#205): Gestionar invitaciones de amistad | [UTB-5:shouldFindAllFriendRequests](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que se obtienen todas las invitaciones de amistad. | Implementada | Unitaria en backend |
| HU-(ISSUE#205): Gestionar invitaciones de amistad | [UTB-5:shouldAcceptFriendRequest](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que se ha aceptado una invitación de amistad. | Implementada | Unitaria en backend |
| HU-(ISSUE#205): Gestionar invitaciones de amistad | [UTB-5:shouldNotAcceptFriendRequest](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que no se ha aceptado una invitación de amistad que no existía previamente. | Implementada | Unitaria en backend |
| HU-(ISSUE#205): Gestionar invitaciones de amistad | [UTB-8:shouldDeleteFriendRequestByEachSideIfTwoUsersBecomeFriends](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que se ha eliminado una invitación de amistad si dos jugadores se hacen  amigos. | Implementada | Unitaria en backend |
| HU-(ISSUE#205): Gestionar invitaciones de amistad | [UTB-7:shouldDeleteFriendRequest](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que se ha rechazado una invitación de amistad. | Implementada | Unitaria en backend |
| HU-(ISSUE#205): Gestionar invitaciones de amistad | [UTB-7:shouldNotDeleteFriendRequest](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que no se ha rechazado una invitación de amistad que no existía previamente. | Implementada | Unitaria en backend |
| HU-(ISSUE#205): Gestionar invitaciones de amistad | [UTB-9:shouldFindAllFriendRequests](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que se obtienen todas las invitaciones de amistad. | Implementada | Unitaria en backend |
| HU-(ISSUE#205): Gestionar invitaciones de amistad | [UTB-9:shouldNotReturnAllFriendRequests](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica qun jugador no puede obtener las invitaciones de amistad de otro jugador | Implementada | Unitaria en backend |
| HU-(ISSUE#205): Gestionar invitaciones de amistad | [UTB-10:shouldAcceptFriendRequest](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que se ha aceptado una invitación de amistad. | Implementada | Unitaria en backend |
| HU-(ISSUE#205): Gestionar invitaciones de amistad | [UTB-10:shouldNotAcceptFriendRequest](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que un usuario no puede aceptar invitaciones de amistad por otro. | Implementada | Unitaria en backend |
| HU-(ISSUE#205): Gestionar invitaciones de amistad | [UTB-11:shouldDenyFriendRequest](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que se ha rechazado una invitación de amistad. | Implementada | Unitaria en backend |
| HU-(ISSUE#205): Gestionar invitaciones de amistad | [UTB-11:shouldNotDenyFriendRequest](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que un usuario no puede rechazar invitaciones de amistad por otro. | Implementada | Unitaria en backend |
| HU-(ISSUE#201): Gestionar amistades | [UTB-12:shouldFindAllFriends](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que se obtienen todos los amigos de un jugador. | Implementada | Unitaria en backend |
| HU-(ISSUE#201): Gestionar amistades | [UTB-12:shouldFindAllFriends](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que se obtienen todos los amigos de un jugador. | Implementada | Unitaria en backend |
| HU-(ISSUE#201): Gestionar amistades | [UTB-13:shouldDeleteFriend](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que se ha dejado de ser amigo de un jugador. | Implementada | Unitaria en backend |
| HU-(ISSUE#201): Gestionar amistades | [UTB-13:shouldNotDeleteFriend](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que no se puede dejar de ser amigo de un jugador si no eran amigos antes. | Implementada | Unitaria en backend |
| HU-(ISSUE#201): Gestionar amistades | [UTB-14:shouldFindAllFriendsOfMinePageable](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que se obtienen todos los amigos de un jugador. | Implementada | Unitaria en backend |
| HU-(ISSUE#201): Gestionar amistades | [UTB-14:shouldNotReturnAllFriends](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica qun jugador no puede obtener los amigos de otro jugador. | Implementada | Unitaria en backend |
| HU-(ISSUE#201): Gestionar amistades | [UTB-15:shouldDeleteFriend](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que se ha dejado de ser amigo de un jugador. | Implementada | Unitaria en backend |
| HU-(ISSUE#201): Gestionar amistades | [UTB-15:shouldNotDeleteFriend](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que un usuario no puede borrar amistades por otro usuario. | Implementada | Unitaria en backend |
| HU-(ISSUE#200): Amigos actuales en línea en la página de inicio | [UTB-16:shouldFindAllFriendsOnline](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que se obtienen todos los amigos en estado online de un usuario. | Implementada | Unitaria en backend |
| HU-(ISSUE#200): Amigos actuales en línea en la página de inicio | [UTB-16:shouldFindAllFriendsOnline](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que se obtienen todos los amigos en estado online de un usuario. | Implementada | Unitaria en backend |
| HU-(ISSUE#200): Amigos actuales en línea en la página de inicio | [UTB-16:shouldChangeUserToOnline](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que un jugador ha cambiado su estado a online. | Implementada | Unitaria en backend |
| HU-(ISSUE#200): Amigos actuales en línea en la página de inicio | [UTB-17:shouldChangeUserToOffline](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que un jugador ha cambiado su estado a offline. | Implementada | Unitaria en backend |
| HU-(ISSUE#200): Amigos actuales en línea en la página de inicio | [UTB-16:shouldFindAllFriendsOnlineOfMine](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que se obtienen todos los amigos en estado online de un usuario. | Implementada | Unitaria en backend |

#### 5.2.1 Matriz de trazabilidad del módulo estadístico
| Historia de Usuario | Prueba | Descripción | Estado |Tipo |
|---------------------|--------|-------------|--------|--------|
| HU-(ISSUE#55): Logros | [UTB-1:shouldFindAll](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementControllerTests.java) | Verifica que se encuentran todos los logros. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-1:shouldFindAchievement](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementControllerTests.java) | Verifica que se encuentra el logro especificado. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-1:shouldReturnNotFoundAchievement](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementControllerTests.java) | Verifica que salta una excepción si no se encuentra el logro especificado. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-1:shouldCreateAchievement](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementControllerTests.java) | Verifica que se crea un logro. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-1:shouldNotCreateAchievement](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementControllerTests.java) | Verifica que no se crea un logro si no eres admin. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-1:shouldUpdateAchievement](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementControllerTests.java) | Verifica que se actualiza un logro. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-1:shouldNotUpdateAchievement](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementControllerTests.java) | Verifica que no se actualiza un logro si no eres admin. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-1:shouldReturnNotfoundUpdateAchievement](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementControllerTests.java) | Verifica que no se puede actualizar un logro que no existe. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-1:shouldDeleteAchievement](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementControllerTests.java) | Verifica que se puede borrar un logro. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-1:shouldNotDeleteAchievement](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementControllerTests.java) | Verifica que no se borra un logro si no eres admin. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-1:shouldGetAchievements](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementServiceTests.java) | Verifica que se encuentran todos los logros. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-1:shouldGetAchievementById](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementServiceTests.java) | Verifica que se puede encontrar un logro especificando su id. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-1:shouldNotGetById](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementServiceTests.java) | Verifica que se obtiene null si se trata de buscar un id que no está asociado a ningún logro. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-1:shouldGetAchievementByName](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementServiceTests.java) | Verifica que se puede encontrar un logro especificando su nombre. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-1:shouldNotGetByName](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementServiceTests.java) | Verifica que se obtiene null si se trata de buscar un nombre que no está asociado a ningún logro. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-1:shouldSaveAchievement](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementServiceTests.java) | Verifica que se puede guardar un logro. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-1:shouldDeleteAchievement](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementServiceTests.java) | Verifica que se puede borrar un logro. | Implementada | Unitaria en backend |
| HU-(ISSUE#269): Módulo estadístico | [UTB-1:shouldGetGlobalStatistics](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/GlobalStatisticsRestControllerTests.java) | Verifica que se pueden obtener las estadísticas globales. | Implementada | Unitaria en backend |
| HU-(ISSUE#269): Módulo estadístico | [UTB-1:shouldFindGlobalStatistics](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementServiceTests.java) | Verifica que se pueden encontrar las estadísticas globales. | Implementada | Unitaria en backend |
| HU-(ISSUE#269): Módulo estadístico | [UTB-1:shouldFindMaxMatchesPlayedByPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Asegura que se obtiene el número máximo de partidas jugadas por un determinado jugador. | Implementada | Unitaria en backend |
| HU-(ISSUE#269): Módulo estadístico | [UTB-1:shouldFindPlayersThatPlayedMoreMatches](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Asegura que se obtienen los jugadores que han jugado más partidas. | Implementada | Unitaria en backend |
| HU-(ISSUE#269): Módulo estadístico | [UTB-1:shouldFindMaxMatchesWonByPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/user/UserRepositoryTests.java) | Verifica que se obtiene el número máximo de partidas ganadas por un determinado jugador. | Implementada | Unitaria en backend |
| HU-(ISSUE#269): Módulo estadístico | [UTB-1:shouldFindPlayersThatWonMoreMatches](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que se obtienen los jugadores que han ganado más partidas. | Implementada | Unitaria en backend |
| HU-(ISSUE#269): Módulo estadístico | [UTB-1:shouldFindMaxCardsPlacedByPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Asegura que se obtiene el número máximo de cartas colocadas por un determinado jugador. | Implementada | Unitaria en backend |
| HU-(ISSUE#269): Módulo estadístico | [UTB-1:shouldFindPlayersThatPlacedMoreCards](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Asegura que se obtienen los jugadores que han colocado más cartas. | Implementada | Unitaria en backend |
| HU-(ISSUE#269): Módulo estadístico | [UTB-1:shouldFindTotalPlayTimeByPlayers](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que se obtiene el tiempo total de juego de todos los jugadores. | Implementada | Unitaria en backend |
| HU-(ISSUE#269): Módulo estadístico | [UTB-1:shouldFindMaxPlayTimeByPlayers](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que se obtiene el tiempo máximo jugado de entre todos los jugadores. | Implementada | Unitaria en backend |
| HU-(ISSUE#269): Módulo estadístico | [UTB-1:shouldFindPlayersThatPlayedMoreTime](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Asegura que se obtienen los jugadores que han jugado más tiempo. | Implementada | Unitaria en backend |
| HU-(ISSUE#269): Módulo estadístico | [UTB-1:shouldFindMinTimeByPlayerInOneMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que se puede obtiene el mínimo tiempo de juego de entre todos los jugadores y partidas. | Implementada | Unitaria en backend |
| HU-(ISSUE#269): Módulo estadístico | [UTB-1:shouldFindPlayersThatPlayedFaster](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que se obtienen los jugadores cuyo tiempo de juego ha sido el mínimo. | Implementada | Unitaria en backend |
| HU-(ISSUE#269): Módulo estadístico | [UTB-1:shouldFindOrderByMatchesPlayedDesc](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Asegura que se obtienen los jugadores en orden descendente según el número de partidas jugadas. | Implementada | Unitaria en backend |
| HU-(ISSUE#269): Módulo estadístico | [UTB-1:shouldFindOrderByMatchesWonDesc](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que se obtienen los jugadores en orden descendente según el número de partidas ganadas. | Implementada | Unitaria en backend |


### 5.3 Matriz de Trazabilidad entre Pruebas e Historias de Usuario

| Prueba             | HU-(ISSUE#33) | HU-(ISSUE#34) | HU-(ISSUE#35) | HU-(ISSUE#36) | HU-(ISSUE#37) | HU-(ISSUE#38) | HU-(ISSUE#39) | HU-(ISSUE#40) | HU-(ISSUE#41) | HU-(ISSUE#42) | HU-(ISSUE#43) | HU-(ISSUE#44)  | HU-(ISSUE#203) |   HU-(ISSUE#274) |  HU-(ISSUE#275) |  HU-(ISSUE#276) |  HU-(ISSUE#277) |  HU-(ISSUE#278) |  HU-(ISSUE#279) |  HU-(ISSUE#280) |  HU-(ISSUE#281) | HU-(ISSUE#285) | HU-(ISSUE#286) | HU-(ISSUE#287) | HU-(ISSUE#291) | HU-(ISSUE#304) | HU-(ISSUE#305) |
|--------------------|-------|-------|-------|-------|-------|------|------|------|------|------|------|------|------|------|------|------|------|------|------|------|------|------|------|------|------|------|------|
| UTB-1:shouldCreateMatch                                          | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  | 
| UTB-1:shouldNotCreateMatch                                       | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  | 
| UTB-1:shouldNotCreateMatchIfAlreadyInAMatch                      | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  | 
| UTB-9:shouldInitializeMatch                                      | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  | 
| UTB-9:shouldNotInitializeMatch                                   | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  | 
| UTB-2:shouldSaveMatch                                            | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-3:shouldDeleteMatch                                          |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-4:shouldDeleteMatch                                          |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-5:deletePlayerFromMatch                                      |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-5:shouldRemovePlayerFromMatch                                |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-5:shouldRemovePlayerFromStartedMatch                         |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-6:shouldNotDeleteOtherPlayerFromNotFoundMatch                |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-7:shouldNotDeleteOtherNotFoundPlayerFromMatch                |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-5:shouldNotRemovePlayerFromMatch                             |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-9:shouldFindWaiting                                          |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-9:shouldFindWatchable                                        |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-9:shouldFindAllByFilter                                      |  |  |  |  | X| X|  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |
| UTB-9:shouldFindMatchById                                        |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  | 
| UTB-9:shouldFindMatchById                                        |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  | 
| UTB-9:shouldReturnNotFoundMatchById                              |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  | 
| UTB-9:shouldNotFindMatchById                                     |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  | 
| UTB-9:shouldFindMatchesOfUser                                    |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |
| UTB-9:shouldFindMatchesOfUser                                    |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |
| UTB-9:shouldFindCurrentMatchOfPlayer                             |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-9:shouldNotCurrentMatchOfPlayer                              |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-9:shouldSpectateMatchBeingAdmin                              |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-9:shouldSpectateMatchBeingPlayer                             |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-9:shouldSpectateMatchBeingFriend                             |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-9:shouldNotSpectateMatch                                     |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-9:shouldCheckUserCanBeInMatch                                |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-9:shouldUpdateNewTurn                                        |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-9:shouldAddNewPlayer                                         |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  | 
| UTB-9:shouldAddNewPlayer                                         |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  | 
| UTB-9:shouldNotAddNewPlayerNotAllowed                            |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  | 
| UTB-9:shouldNotAddNewPlayerNotFound                              |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  | 
| UTB-9:shouldNotAddNewPlayerToNotWaitingMatch                     |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  | 
| UTB-9:shouldNotAddNewPlayer                                      |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  | 
| UTB-9:shouldStartMatch                                           |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-9:shouldStartMatch                                           |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-9:shouldNotStartMatch                                        |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-9:shouldNotStartIncompleteMatch                              |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-9:shouldNotStartIncompleteCooperativeMatch                   |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-9:shouldNotStartStartedMatch                                 |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-10:shouldDeleteOwnPlayerFromMatch                            |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-10:shouldKickPlayerFromMatch                                 |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-11:shouldFindAllCardsPlacedOfMatch                           |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-11:shouldFindAllCardsNotPlacedOfMatch                        |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-11:shouldFindAllCardsPlacedOfPlayer                          |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-11:shouldFindAllCardsNotPlacedOfPlayer                       |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-11:shouldFindNumberOfCardsNotPlacedOfPlayer                  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-11:shouldGetLastCardPlaced                                   |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-12:shouldPenultimateCardPlaced                               |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-13:shouldGetAllPlacedCardsOfMatch                            |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-14:shouldGetAllNotPlacedCardsOfMatch                         |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-15:shouldGetAllPlacedCardsOfPlayer                           |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-16:shouldGetAllNotPlacedCardsOfPlayer                        |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-16:shouldGetAllCardsOfPlayer                                 |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |
| UTB-16:shouldSaveCard                                            |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |
| UTB-17:shouldNotValidateTurnBecauseYouPlacedMoreCardsThanAllowed |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-18:shouldNotValidateTurnBecauseYouDoNotOwnTheseCards         |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-19:shouldNotValidateTurn                                     |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-20:shouldNotValidateTurnBecauseYouHaveNotPlacedEnoughCards   |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-22:shouldValidateTurn                                        |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-23:shouldChargeHand                                          |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-24:shouldCreateInitialHandCard                               |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-25:shouldCreateNewCard                                       |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-26:shouldGetImpossiblePositions                              |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-27:shouldGetImpossiblePositionsCooperative                   |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-28:shouldCreateInitialCards                                  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-28:shouldChangeFirstCards                                    |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  | 
| UTB-28:shouldNotChangeFirstCardsTwice                            |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  | 
| UTB-28:shouldNotChangeFirstCards                                 |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  | 
| UTB-29:shouldFindAll                                             |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-30:shouldFindAll                                             |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-31:shouldFindStarted                                         |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-32:searchAllCardsInHandOfMatch                               |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-33:serachAllCardsPlacedOfMatch                               |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-34:searchAllCardsInHandOfPlayerInMatch                       |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-35:searchAllCardsPlacedOfPlayerInMatch                       |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-35:shouldChangeFirstCards                                    |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  | 
| UTB-28:shouldNotChangeFirstCardsOfOtherUser                      |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  | 
| UTB-36:makeValidTurn                                             |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-37:makeInvalidTurnNoPrivileges                               |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-38:makeInvalidTurnBadTurn                                    |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-39:shouldGetAllCommentsOfMatch                               |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  | 
| UTB-39:shouldAddComment                                          |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  | 
| UTB-39:shouldGetAllCommentsOfMatch                               |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  | 
| UTB-39:shouldAddComment                                          |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  | 
| UTB-39:shouldNotAddComment                                       |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  | 
| UTB-39:shouldSaveState                                           |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-40:shouldStartTurnOfPlayer                                   |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-40:shouldNotStartTurnOfPlayer                                |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-41:shouldSaveServiceOfPlayerInMatch                          |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-42:shouldGetTurnOfPlayer                                     |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-43:shouldNotGetTurnOfPlayer                                  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-43:shouldOrderPlayersForRoundNumberGreaterThanOne            |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-43:shouldOrderPlayersForInitialRound                         |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-43:shouldFinishMatch                                         |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-43:shouldFinishMatchWithNoWinners                            |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-43:shouldFinishMatchInCooperative                            |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-43:shouldFinishMatchInCooperativeWithOneWinner               |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |
| UTB-43:shouldFinishMatchInCooperativeWithNoWinners               |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-43:shouldMarkLoserFromMatch                                  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-43:shouldNotMarkLoserFromMatch                               |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-43:shouldMarkLoserFromMatchExited                            |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-28:shouldCheckGameOver                                       |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-28:shouldCheckFinishMatch                                    |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-28:shouldCheckPossiblePositions                              |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-28:shouldCheckPossiblePositionsForCooperative                |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-44:shouldValidateSelectedEnergy                              |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-44:shouldValidateSelectedEnergyIfBrake                       |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-45:shouldNotValidateSelectedEnergy                           |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-46:shouldFindStateOfPlayerInMatch                            |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-47:shouldNotFindStateOfPlayerInMatch                         |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-48:shouldUseEnergy                                           |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-48:shouldNotUseEnergyNotTheUser                              |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |
| UTB-48:shouldNotUseEnergyBeforeRoundTwo                          |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |
| UTB-48:shouldNotUseEnergyOutOfTurn                               |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-48:shouldNotUseEnergyNotEnoughEnergy                         |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-48:shouldNotUseEnergyTwoTimes                                |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |
| UTB-48:shouldNotUseEnergyNonExistentEnergy                       |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |
| UTB-48:shouldNotUseEnergyReverseNorJumpTeammate                  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |
| UTB-9:checkTimeHasPassed                                         |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-9:checkTimeHasBarelyPassed                                   |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-49:shouldUpdateOwnUser                                       |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldNotUpdateUser                                       |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldReturnBadRequestToUpdateUser                        |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldRegisterUser                                        |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|
| UTB-49:shouldNotRegisterUserWithExistingUsername                 |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|
| UTB-49:shouldFindAll                                             |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldFindUserByUsername                                  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldNotFindUserByUsername                               |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldFindUserById                                        |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldNotFindUserById                                     |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldFindAllByAuthority                                  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldNotFindAllByAuthority                               |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldFindCurrentUser                                     |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldNotFindCorrectCurrentUser                           |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldNotFindAuthenticated                                |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldFindAllUsers                                        |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldFindAllUsersByPage                                  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldFindUsersByUsername                                 |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldFindSingleUser                                      |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldNotFindSingleUserWithBadID                          |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldExistUser                                           |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldNotExistUser                                        |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldUpdateUser                                          |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldNotUpdateUserWithAnExistingUsername                 |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldInsertUser                                          |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldDeleteUser                                          |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldCreateAdminUser                                     |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldCreatePlayerUser                                    |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldFindAll                                             |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldFindAllWithAuthority                                |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldNotFindAllWithAuthority                             |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldFindAllAuths                                        |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldReturnUser                                          |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldReturnOwnUser                                       |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldNotReturnUser                                       |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldCreateUser                                          |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldNotCreateUser                                       |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldUpdateUser                                          |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldReturnNotFoundUpdateUser                            |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldDeleteOtherUser                                     |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldNotDeleteOtherUser                                  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldNotDeleteLoggedUser                                 |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldReturnNotFoundDeleteUser                            |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-49:shouldFindByName                                          |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  | 
| UTB-49:shouldNotFindByName                                       |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  | 
| UTB-49:shouldFindAllAuthorities                                  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  | 
| UTB-49:shouldFindAuthoritiesByAuthority                          |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  | 
| UTB-49:shouldNotFindAuthoritiesByIncorrectAuthority              |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  | 
| UTB-49:shouldAuthenticateUser                                    |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  | 
| UTB-49:shouldValidateToken                                       |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  | 
| UTB-49:shouldNotValidateToken                                    |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  | 
| UTB-49:shouldLogOutUser                                          |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  | 
| UTB-49:shouldNotLogOutUserOtherThanYours                         |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  | 

#### 5.3.1. Matriz de Trazabilidad entre Pruebas e Historias de Usuario del módulo social

| Prueba             | HU-(IISUE#204) | HU-(ISSUE#205) | HU-(ISSUE#201) | HU-(ISSUE#200) |
|--------------------|-------|-------|-------|-------|
| UTB-2:shouldAddFriendRequest                                      |X| | | |
| UTB-2:shouldNotAddFriendRequest                                   |X| | | |
| UTB-2:shouldNotSendFriendRequestToSelf                            |X| | | |
| UTB-4:shouldCreateFriendRequest                                   |X| | | |
| UTB-4:shouldNotCreateFriendRequest                                |X| | | |
| UTB-5:shouldFindAllFriendRequests                                 | |X| | |
| UTB-5:shouldFindAllFriendRequests                                 | |X| | |
| UTB-10:shouldAcceptFriendRequest                                  | |X| | |
| UTB-10:shouldNotAcceptFriendRequest                               | |X| | |
| UTB-8:shouldDeleteFriendRequestByEachSideIfTwoUsersBecomeFriends  | |X| | |
| UTB-7:shouldDeleteFriendRequest                                   | |X| | |
| UTB-7:shouldNotDeleteFriendRequest                                | |X| | |
| UTB-9:shouldFindAllFriendRequests                                 | |X| | |
| UTB-9:shouldNotReturnAllFriendRequests                            | |X| | |
| UTB-10:shouldAcceptFriendRequest                                  | |X| | |
| UTB-10:shouldNotAcceptFriendRequest                               | |X| | |
| UTB-11:shouldDenyFriendRequest                                    | |X| | |
| UTB-11:shouldNotDenyFriendRequest                                 | |X| | |
| UTB-12:shouldFindAllFriends                                       | | |X| |
| UTB-12:shouldFindAllFriends                                       | | |X| |
| UTB-13:shouldDeleteFriend                                         | | |X| |
| UTB-13:shouldNotDeleteFriend                                      | | |X| |
| UTB-14:shouldFindAllFriendsOfMinePageable                         | | |X| |
| UTB-14:shouldNotReturnAllFriends                                  | | |X| |
| UTB-15:shouldDeleteFriend                                         | | |X| |
| UTB-15:shouldNotDeleteFriend                                      | | |X| |
| UTB-12:shouldFindAllFriendsOnline                                 | | | |X|
| UTB-12:shouldFindAllFriendsOnline                                 | | | |X|
| UTB-16:shouldChangeUserToOnline                                   | | | |X|
| UTB-17:shouldChangeUserToOffline                                  | | | |X|
| UTB-12:shouldFindAllFriendsOnlineOfMine                           | | | |X|

#### 5.3.1. Matriz de Trazabilidad entre Pruebas e Historias de Usuario del módulo estadístico

| Prueba             | HU-(IISUE#55) | HU-(ISSUE#269)
|--------------------|-------|-------|
| UTB-1:shouldFindAll                                               |X| |
| UTB-1:shouldFindAchievement                                       |X| |
| UTB-1:shouldReturnNotFoundAchievement                             |X| |
| UTB-1:shouldCreateAchievement                                     |X| |
| UTB-1:shouldNotCreateAchievement                                  |X| |
| UTB-1:shouldUpdateAchievement                                     |X| |
| UTB-1:shouldNotUpdateAchievement                                  |X| |
| UTB-1:shouldReturnNotfoundUpdateAchievement                       |X| |
| UTB-1:shouldDeleteAchievement                                     |X| |
| UTB-1:shouldNotDeleteAchievement                                  |X| |
| UTB-1:shouldGetAchievements                                       |X| |
| UTB-1:shouldGetAchievementById                                    |X| |
| UTB-1:shouldNotGetById                                            |X| |
| UTB-1:shouldGetAchievementByName                                  |X| |
| UTB-1:shouldNotGetByName                                          |X| |
| UTB-1:shouldSaveAchievement                                       |X| |
| UTB-1:shouldDeleteAchievement                                     |X| |
| UTB-1:shouldGetGlobalStatistics                                   | |X|
| UTB-1:shouldFindGlobalStatistics                                  | |X|
| UTB-1:shouldFindMaxMatchesPlayedByPlayer                          | |X|
| UTB-1:shouldFindPlayersThatPlayedMoreMatches                      | |X|
| UTB-1:shouldFindMaxMatchesWonByPlayer                             | |X|
| UTB-1:shouldFindPlayersThatWonMoreMatches                         | |X|
| UTB-1:shouldFindMaxCardsPlacedByPlayer                            | |X|
| UTB-1:shouldFindPlayersThatPlacedMoreCards                        | |X|
| UTB-1:shouldFindTotalPlayTimeByPlayers                            | |X|
| UTB-1:shouldFindMaxPlayTimeByPlayers                              | |X|
| UTB-1:shouldFindPlayersThatPlayedMoreTime                         | |X|
| UTB-1:shouldFindMinTimeByPlayerInOneMatch                         | |X|
| UTB-1:shouldFindPlayersThatPlayedFaster                           | |X|
| UTB-1:shouldFindOrderByMatchesPlayedDesc                          | |X|
| UTB-1:shouldFindOrderByMatchesWonDesc                             | |X|





## 6. Criterios de Aceptación

- Todas las pruebas unitarias deben pasar con éxito antes de la entrega final del proyecto.
- La cobertura de código debe ser al menos del 70%.
- No debe haber fallos críticos en las pruebas de integración y en la funcionalidad.

## 7. Conclusión

Este plan de pruebas establece la estructura y los criterios para asegurar la calidad del software desarrollado. Es responsabilidad del equipo de desarrollo y pruebas seguir este plan para garantizar la entrega de un producto funcional y libre de errores.
