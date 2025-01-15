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
| HU-(ISSUE#33): Crear partida | [UTB-2:shouldNotCreateMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | No se crea partida si el usuario no está logueado. | Implementada | Unitaria en backend |
| HU-(ISSUE#33): Crear partida | [UTB-3:shouldNotCreateMatchIfAlreadyInAMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | No se crea partida si el usuario ya está en una partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#33): Crear partida | [UTB-4:shouldSaveMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que la partida creada ha sido guardada en la base de datos. | Implementada | Unitaria en backend |
| HU-(ISSUE#33): Crear partida | [UTB-5:shouldInitializeMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que una partida se crea correctamente. | Implementada | Unitaria en backend |
| HU-(ISSUE#33): Crear partida | [UTB-6:shouldNotInitializeMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que una partida en cooperativo no puede crearse con mínimo 3 jugadores como máximo de jugadores. | Implementada | Unitaria en backend |
| HU-(ISSUE#35): Eliminar partida | [UTB-7:shouldDeleteMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que la partida ha sido eliminada. | Implementada | Unitaria en backend |
| HU-(ISSUE#35): Eliminar partida | [UTB-8:shouldDeleteMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que la partida ha sido eliminada. | Implementada | Unitaria en backend |
| HU-(ISSUE#279): Entrar en partida | [UTB-9:shouldAddNewPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Asegura que un jugador ha sido añadido a una partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#279): Entrar en partida | [UTB-10:shouldAddNewPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Asegura que un jugador ha sido añadido a una partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#279): Entrar en partida | [UTB-11:shouldNotAddNewPlayerNotAllowed](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Asegura que un jugador no pueda obligar a otro jugador a entrar en una partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#279): Entrar en partida | [UTB-12:shouldNotAddNewPlayerNotFound](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Asegura que un jugador no pueda añadir a un jugador inexistente. | Implementada | Unitaria en backend |
| HU-(ISSUE#279): Entrar en partida | [UTB-13:shouldNotAddNewPlayerToNotWaitingMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Asegura que un jugador no puede añadirse a una partida si esta no está en estado "WAITING" (esperando a que se unan jugadores). | Implementada | Unitaria en backend |
| HU-(ISSUE#279): Entrar en partida | [UTB-14:shouldNotAddNewPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Asegura que un jugador no puede añadirse a una partida si ya está en una. | Implementada | Unitaria en backend |
| HU-(ISSUE#36): Expulsar a otro jugador | [UTB-15:deletePlayerFromMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Asegura que un jugador ha sido expulsado de una partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#36): Expulsar a otro jugador | [UTB-16:shouldRemovePlayerFromMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Asegura que un jugador ya no esta en una partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#36): Expulsar a otro jugador | [UTB-17:shouldRemovePlayerFromStartedMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Asegura que un jugador pierde si sale de una partida empezada. | Implementada | Unitaria en backend |
| HU-(ISSUE#36): Expulsar a otro jugador | [UTB-18:shouldNotDeleteOtherPlayerFromNotFoundMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Asegura que un jugador no ha sido expulsado de una partida que no existe. | Implementada | Unitaria en backend |
| HU-(ISSUE#36): Expulsar a otro jugador | [UTB-19:shouldNotDeleteOtherNotFoundPlayerFromMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Asegura que un jugador no ha sido expulsado de una partida en la que ese jugador no forma parte. | Implementada | Unitaria en backend |
| HU-(ISSUE#36): Expulsar a otro jugador | [UTB-20:shouldNotRemovePlayerFromMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Asegura que un jugador no es expulsado de una partida por alguien que no sea el creador. | Implementada | Unitaria en backend |
| HU-(ISSUE#38): Visualizar partidas activas en el momento | [UTB-21:shouldFindWaiting](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que una partida se encuentra esperando a jugadores. | Implementada | Unitaria en backend |
| HU-(ISSUE#38): Visualizar partidas activas en el momento | [UTB-22:shouldFindWatchable](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que una partida se encuentra visualizable para los espectadores. | Implementada | Unitaria en backend |
| HU-(ISSUE#278): Filtración de partidas | [UTB-23:shouldFindAllByFilter](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que se encuentran las partidas del filtro especificado. | Implementada | Unitaria en backend |
| HU-(ISSUE#281): Visualizar partida actual | [UTB-24:shouldFindMatchById](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que una partida se encuentra a partir de su id. | Implementada | Unitaria en backend |
| HU-(ISSUE#281): Visualizar partida actual | [UTB-25:shouldFindMatchById](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que una partida se encuentra a partir de su id. | Implementada | Unitaria en backend |
| HU-(ISSUE#281): Visualizar partida actual | [UTB-26:shouldReturnNotFoundMatchById](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que no se encuentra ninguna partida si el id especificado no se corresponde con el id de ninguna. | Implementada | Unitaria en backend |
| HU-(ISSUE#281): Visualizar partida actual | [UTB-27:shouldNotFindMatchById](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que no se encuentra ninguna partida si el id especificado no se corresponde con el id de ninguna. | Implementada | Unitaria en backend |
| HU-(ISSUE#37): Visualizar partidas jugadas | [UTB-28:shouldFindMatchesOfUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que se encuentran las partidas del jugador especificado. | Implementada | Unitaria en backend |
| HU-(ISSUE#281): Visualizar partida actual | [UTB-29:shouldFindCurrentMatchOfPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que se encuentra la partida en la que está el jugador actualmente. | Implementada | Unitaria en backend |
| HU-(ISSUE#281): Visualizar partida actual | [UTB-30:shouldNotCurrentMatchOfPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que, si el jugador no está jugando, no se encuentra ninguna partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#37): Visualizar partidas jugadas | [UTB-31:shouldFindMatchesOfUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que se encuentran las partidas del jugador especificado. | Implementada | Unitaria en backend |
| HU-(ISSUE#38): Visualizar partidas activas en el momento | [UTB-32:shouldSpectateMatchBeingAdmin](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que puedes ser espectador de una partida siendo admin. | Implementada | Unitaria en backend |
| HU-(ISSUE#38): Visualizar partidas activas en el momento | [UTB-33:shouldSpectateMatchBeingPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que puedes ser espectador de una partida de la cual formas parte. | Implementada | Unitaria en backend |
| HU-(ISSUE#38): Visualizar partidas activas en el momento | [UTB-34:shouldSpectateMatchBeingFriend](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que puedes ser espectador de una partida de la cual eres amigo de todos los jugadores. | Implementada | Unitaria en backend |
| HU-(ISSUE#38): Visualizar partidas activas en el momento | [UTB-35:shouldNotSpectateMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que no puedes ser espectador de una partida si no tienes permiso para ello. | Implementada | Unitaria en backend |
| HU-(ISSUE#38): Visualizar partidas activas en el momento | [UTB-36:shouldCheckUserCanBeInMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que se comprueba correctamente si un usuario puede estar visualizando una partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#38): Visualizar partidas activas en el momento | [UTB-37:shouldUpdateNewTurn](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que ocurre correctamente el cambio de turno. | Implementada | Unitaria en backend |
| HU-(ISSUE#39): Salir de la partida | [UTB-38:shouldKickPlayerFromMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Asegura que el creador ha echado a otro jugador de la partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#39): Salir de la partida | [UTB-39:shouldDeleteOwnPlayerFromMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Asegura que el jugador ha salido de la partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#34): Iniciar una partida | [UTB-40:shouldStartMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que una partida se inicia correctamente. | Implementada | Unitaria en backend |
| HU-(ISSUE#34): Iniciar una partida | [UTB-41:shouldStartMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/IsolatedCardServiceTests.java) | Verifica que una partida se inicia correctamente. | Implementada | Unitaria en backend |
| HU-(ISSUE#34): Iniciar una partida | [UTB-42:shouldNotStartMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que una partida no puede iniciarse si no existe ni si no eres el creador de esta. | Implementada | Unitaria en backend |
| HU-(ISSUE#34): Iniciar una partida | [UTB-43:shouldNotStartIncompleteMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que una partida no puede iniciarse con mínimo 2 jugadores. | Implementada | Unitaria en backend |
| HU-(ISSUE#34): Iniciar una partida | [UTB-44:shouldNotStartIncompleteCooperativeMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que una partida en cooperativo no puede iniciarse con mínimo 3 jugadores. | Implementada | Unitaria en backend |
| HU-(ISSUE#34): Iniciar una partida | [UTB-45:shouldNotStartStartedMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que una partida no puede iniciarse si ya ha empezado. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-46:shouldFindAllCardsPlacedOfMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/CardRepositoryTests.java) | Verifica que se obtienen todas las cartas de una partida determinada. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-47:shouldFindAllCardsNotPlacedOfMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/CardRepositoryTests.java) | Asegura que se obtienen todas las cartas no colocadas de una partida determinada. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-48:shouldFindAllCardsPlacedOfPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/CardRepositoryTests.java) | Verifica que se obtienen todas las cartas colocadas de un jugador y partida determinados. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-49:shouldFindAllCardsNotPlacedOfPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/CardRepositoryTests.java) | Verifica que se obtienen todas las cartas no colocadas de un jugador y partida determinados. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-50:shouldFindNumberOfCardsNotPlacedOfPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/CardRepositoryTests.java) | Asegura que se obtiene el número de cartas no colocadas de un jugador y partida determinados. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-51:shouldGetLastCardPlaced](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Verifica que se obtiene la última carta colocada. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-52:shouldPenultimateCardPlaced](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Verifica que se obtiene la penúltima carta colocada. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-53:shouldGetAllPlacedCardsOfMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Verifica que se obtienen todas las cartas colocadas en una determinada partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-54:shouldGetAllNotPlacedCardsOfMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Verifica que se obtienen todas las cartas no colocadas en una determinada partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-55:shouldGetAllPlacedCardsOfPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Verifica que se obtienen todas las cartas colocadas en una partida determinada y por un jugador determinado. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-56:shouldGetAllNotPlacedCardsOfPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Verifica que se obtienen todas las cartas no colocadas en una partida determinada y por un jugador determinado. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-57:shouldGetAllCardsOfPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Verifica que se obtienen todas las cartas colocadas o no de un jugador determinado. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-58:shouldSaveCard](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Verifica que las cartas de un jugador se guardan | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-59:shouldValidateTurn](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Asegura que un turno es válido. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-60:shouldChargeHand](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Valida que una mano ha sido cargada correctamente por nuevas cartas. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-61:shouldCreateInitialHandCard](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Valida que a cada jugador se le ha creado una nueva carta inicial al principio de la partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-62:shouldCreateNewCard](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Valida que se ha creado una nueva carta. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-63:shouldCreateInitialCards](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Asegura que se crean las cartas iniciales colocadas ya en el tablero al principio de una partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#291): Cambiar mano inicial de cartas | [UTB-64:shouldChangeFirstCards](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Asegura que se han cambiado las cartas de la mano inicial. | Implementada | Unitaria en backend |
| HU-(ISSUE#291): Cambiar mano inicial de cartas | [UTB-65:shouldNotChangeFirstCardsTwice](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Valida que no es posible cambiar las cartas de la mano inicial más de una vez. | Implementada | Unitaria en backend |
| HU-(ISSUE#291): Cambiar mano inicial de cartas | [UTB-66:shouldNotChangeFirstCards](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Valida que solo se puede cambiar las cartas de la mano inicial en la primera ronda de la partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-67:shouldNotValidateTurnBecauseYouPlacedMoreCardsThanAllowed](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Asegura que un turno no es válido si el jugador ha colocado más cratas de las que están permitidas en un determinado número de ronda de la partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-68:shouldNotValidateTurnBecauseYouDoNotOwnTheseCards](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Asegura que un turno no es válido si el jugador ha colocado cartas que no le pertenecen. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-69:shouldNotValidateTurn](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Asegura que un turno no es válido si el jugador ha colocado cartas que no son correctas para validar una jugada. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-70:shouldNotValidateTurnBecauseYouHaveNotPlacedEnoughCards](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Asegura que un turno no es válido si el jugador ha colocado menos cartas que las que corresponden. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-71:shouldNotValidateTurnBecauseCardsDoNotExist](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Asegura que un turno no es válido si el jugador ha colocado cartas que estaban previamente en su mano. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-72:shouldGetImpossiblePositions](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Valida que se obtienen las posiciones imposibles en las que una carta no puede ser colocada. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-73:shouldGetImpossiblePositionsCooperative](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/IsolatedCardServiceTests.java) | Valida que se obtienen las posiciones imposibles en las que una carta no puede ser colocada en una partida en modo Cooperativo. | Implementada | Unitaria en backend |
| HU-(ISSUE#44): Controlar partidas | [UTB-74:shouldFindAll](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que se muestran todas las partidas. | Implementada | Unitaria en backend |
| HU-(ISSUE#44): Controlar partidas | [UTB-75:shouldFindAll](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que se muestran todas las partidas. | Implementada | Unitaria en backend |
| HU-(ISSUE#44): Controlar partidas | [UTB-76:shouldFindStarted](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchControllerTests.java) | Verifica que se muestran todas las partidas empezadas. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-77:searchAllCardsInHandOfMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/CardControllerTests.java) | Valida que se devuelven todas las cartas no colocadas de una partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-78:searchAllCardsPlacedOfMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/CardControllerTests.java) | Valida que se devuelven todas las cartas colocadas de una partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-79:searchAllCardsInHandOfPlayerInMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/CardControllerTests.java) | Valida que se devuelven todas las cartas no colocadas de un jugador en una partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-80:searchAllCardsPlacedOfPlayerInMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/CardControllerTests.java) | Valida que se devuelven todas las cartas no colocadas de un jugador en una partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#291): Cambiar mano inicial de cartas | [UTB-81:shouldChangeFirstCards](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/CardControllerTests.java) | Valida que las cartas de la mano inicial se han cambiado. | Implementada | Unitaria en backend |
| HU-(ISSUE#291): Cambiar mano inicial de cartas | [UTB-82:shouldNotChangeFirstCardsOfOtherUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/CardControllerTests.java) | Valida que un usuario no puede cambiar las cartas de mano inicial de otro usuario. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-83:makeValidTurn](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/CardControllerTests.java) | Valida que se puedan enviar cartas válidas para su colocación | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-84:makeInvalidTurnNoPrivileges](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/CardControllerTests.java) | Valida que no se pueden colocar cartas en un turno si intentas hacerte pasar por otro jugador | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-85:makeInvalidTurnBadTurn](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/card/CardControllerTests.java) | Valida que no se pueden colocar cartas en un turno si no eres el jugador al cual le toca | Implementada | Unitaria en backend |
| HU-(ISSUE#276): Chatear en la partida | [UTB-86:shouldGetAllCommentsOfMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/comment/IsolatedCommentServiceTests.java) | Verifica que se obtienen todos los comentarios de una partida determinada | Implementada | Unitaria en backend |
| HU-(ISSUE#276): Chatear en la partida | [UTB-87:shouldAddComment](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/comment/IsolatedCommentServiceTests.java) | Valida se ha guardado un nuevo comentario, asociado a un usuario y partida determinados | Implementada | Unitaria en backend |
| HU-(ISSUE#276): Chatear en la partida | [UTB-88:shouldGetAllCommentsOfMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/comment/CommentControllerTests.java) | Verifica que se obtienen todos los comentarios de una partida determinada | Implementada | Unitaria en backend |
| HU-(ISSUE#276): Chatear en la partida | [UTB-89:shouldAddComment](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/comment/CommentControllerTests.java) | Valida se ha añadido un nuevo comentario, asociado a un usuario y partida determinados | Implementada | Unitaria en backend |
| HU-(ISSUE#276): Chatear en la partida | [UTB-90:shouldNotAddComment](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/comment/CommentControllerTests.java) | Asegura que un usuario no puede añadir un comentario en nombre de otro usuario. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-91:shouldSaveState](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateServiceTests.java) | Verifica que los estados de un jugador se guardan | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-92:shouldStartTurnOfPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateServiceTests.java) | Verifica que el turno de un jugador empieza | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-93:shouldNotStartTurnOfPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateServiceTests.java) | Verifica que el turno de un jugador no empieza si no está en esa partida | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-94:shouldSaveServiceOfPlayerInMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateServiceTests.java) | Verifica que guarda el turno de un jugador| Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-95:shouldGetTurnOfPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateServiceTests.java) | Verifica que existe el turno de un jugador en una partida| Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-96:shouldNotGetTurnOfPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateServiceTests.java) | Verifica que NO existe el turno de un jugador en una partida| Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-97:shouldOrderPlayersForRoundNumberGreaterThanOne](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Asegura que se ordena la lista de jugadores para la primera ronda de juego. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-98:shouldOrderPlayersForInitialRound](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Asegura que se ordena la lista de jugadores para rondas posteriores a la primera. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-99:shouldFinishMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que se termina la partida. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-100:shouldFinishMatchWithNoWinners](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que se termina la partida sin ganadores en caso de empate. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-101:shouldFinishMatchInCooperative](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que si se termina la partida en cooperativo gana todo el equipo. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-102:shouldFinishMatchInCooperativeWithOneWinner](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que si se termina la partida en cooperativo pero el compañero del ganador se salió, solo al ganador se le anota como ganador. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-103:shouldFinishMatchInCooperativeWithNoWinners](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que si se termina la partida en cooperativo sin ganadores en caso de empate. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-104:shouldMarkLoserFromMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que cuando un jugador pierde se le anota correctamente como perdedor. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-105:shouldNotMarkLoserFromMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que cuando un jugador ya había perdido no se le vuelve a anotar como perdedor. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-106:shouldMarkLoserFromMatchExited](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que cuando un jugador se sale de una partida iniciada se le anota correctamente como perdedor. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-107:shouldCheckGameOver](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que se comprueba correctamente si los jugadores han perdido o no. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-108:shouldCheckFinishMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que se comprueba correctamente si una partida podría terminar o no. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-109:shouldCheckPossiblePositions](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que se comprueba correctamente si un jugador está encerrado no. | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar cartas | [UTB-110:shouldCheckPossiblePositionsForCooperative](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java) | Verifica que se comprueba correctamente si un jugador está encerrado no en el modo cooperativo. | Implementada | Unitaria en backend |
| HU-(ISSUE#43): Usar energías | [UTB-111:shouldValidateSelectedEnergy](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateServiceTests.java) | Verifica que se puede seleccionar la energía| Implementada | Unitaria en backend |
| HU-(ISSUE#43): Usar energías | [UTB-112:shouldValidateSelectedEnergyIfBrake](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateServiceTests.java) | Verifica que se puede seleccionar la energía (concretamente frenazo) | Implementada | Unitaria en backend |
| HU-(ISSUE#43): Usar energías | [UTB-113:shouldNotValidateSelectedEnergy](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateServiceTests.java) | Verifica que NO se puede seleccionar la energía| Implementada | Unitaria en backend |
| HU-(ISSUE#43): Usar energías | [UTB-114:shouldFindStateOfPlayerInMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateServiceTests.java) | Verifica que se puede encontrar el estado de un jugador en una partida| Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar energías | [UTB-115:shouldNotFindStateOfPlayerInMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateServiceTests.java) | Verifica que NO se puede encontrar el estado de un jugador en una partida| Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar energías | [UTB-116:shouldUseEnergy](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateControllerTest.java) | Verifica que se puede usar una energía| Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar energías | [UTB-117:shouldNotUseEnergyNotTheUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateControllerTest.java) | Verifica que no se puede usar una energía si el usuario no tiene permisos | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar energías | [UTB-118:shouldNotUseEnergyBeforeRoundTwo](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateControllerTest.java) | Verifica que no se puede usar energía si se está en la ronda 2 o anterior | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar energías | [UTB-119:shouldNotUseEnergyOutOfTurn](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateControllerTest.java) | Verifica que no se puede usar energía si no es el turno del jugador | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar energías | [UTB-120:shouldNotUseEnergyNotEnoughEnergy](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateControllerTest.java) | Verifica que no se puede usar energía si no quedan puntos de energía | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar energías | [UTB-121:shouldNotUseEnergyTwoTimes](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateControllerTest.java) | Verifica que no se puede usar energía si en el mismo turno ya ha usado energía | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar energías | [UTB-122:shouldNotUseEnergyNonExistentEnergy](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateControllerTest.java) | Verifica que no se puede usar un tipo de energía que no se encuentre entre los del juego | Implementada | Unitaria en backend |
| HU-(ISSUE#42): Usar energías | [UTB-123:shouldNotUseEnergyReverseNorJumpTeammate](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/state/StateControllerTest.java) | Verifica que no se puede usar marcha atrás ni salto de compañero si no es posible | Implementada | Unitaria en backend |
| HU-(ISSUE#40): Ver tiempo restante del turno | [UTB-124:checkTimeHasPassed](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java.java) | Verifica que si un jugador se pasa del tiempo de turno pierde| Implementada | Unitaria en backend |
| HU-(ISSUE#40): Ver tiempo restante del turno | [UTB-125:checkTimeHasBarelyPassed](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/match/MatchServiceTests.java.java) | Verifica que si un jugador no se pasa del tiempo de turno no pierde| Implementada | Unitaria en backend |
| HU-(ISSUE#203): Edición del perfil personal | [UTB-126:shouldUpdateOwnUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que un usuario ha podido actualizar su propia información personal | Implementada | Unitaria en backend |
| HU-(ISSUE#203): Edición del perfil personal | [UTB-127:shouldNotUpdateUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que un usuario no puede actualizar la información de otro usuario | Implementada | Unitaria en backend |
| HU-(ISSUE#203): Edición del perfil personal | [UTB-128:shouldReturnBadRequestToUpdateUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que un usuario determinado no puede actualizar su nombre de usuario con uno ya existente en el sistema | Implementada | Unitaria en backend |
| HU-(ISSUE#305): Registrar usuario | [UTB-129:shouldRegisterUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/auth/AuthControllerTests.java) | Verifica que se ha registrado un usuario | Implementada | Unitaria en backend |
| HU-(ISSUE#305): Registrar usuario | [UTB-130:shouldNotRegisterUserWithExistingUsername](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/auth/AuthControllerTests.java) | Verifica que un usuario determinado no puede registrarse con un nombre de usuario ya existente en el sistema | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-131:shouldFindAll](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que se obtienen todos los usuarios | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-132:shouldFindUserByUsername](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que se obtiene un usuario por su nombre de usuario | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-133:shouldNotFindUserByUsername](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que no se obtiene un usuario por su nombre de usuario | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-134:shouldFindUserById](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que se obtiene un usuario por su identificador  | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-135:shouldNotFindUserById](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que no se obtiene un usuario por su identificador  | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-136:shouldFindAllByAuthority](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que se obtienen usuarios por su autoridad  | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-137:shouldNotFindAllByAuthority](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que no se obtienen usuarios por su autoridadad   | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-138:shouldFindCurrentUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserServiceTests.java) | Asegura que se obtiene el usuario actualmente identificado | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-139:shouldNotFindCorrectCurrentUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserServiceTests.java) | Asegura que no se encuentra el usuario actualmente identificado | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-140:shouldNotFindAuthenticated](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserServiceTests.java) | Asegura que no se obtiene el usuario actualmente identificado | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-141:shouldFindAllUsers](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserServiceTests.java) | Verifica que obtienen todos los usuarios | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-142:shouldFindAllUsersByPage](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserServiceTests.java) | Verifica que obtienen todos los usuarios con paginación | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-143:shouldFindUsersByUsername](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserServiceTests.java) | Verifica que obtiene un usuario por su nombre de usuario | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-144:shouldFindSingleUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserServiceTests.java) | Verifica que obtiene un usuario por su identificador | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-145:shouldNotFindSingleUserWithBadID](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserServiceTests.java) | Verifica que no se obtiene un usuario dado un identificador incorrecto | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-146:shouldExistUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserServiceTests.java) | Verifica que un usuario determinado existe dado su nombre de usuario | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-147:shouldNotExistUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserServiceTests.java) | Verifica que un usuario determinado no existe dado su nombre de usuario | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-148:shouldUpdateUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que un usuario determinado puede actualizar su información correctamente | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-149:shouldNotUpdateUserWithAnExistingUsername](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que un usuario determinado no puede actualizar su nombre de usuario con uno ya existente en el sistema | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-150:shouldInsertUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserServiceTests.java) | Verifica que se puede crear un nuevo usuario correctamente | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-151:shouldDeleteUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserServiceTests.java) | Verifica que se puede borrar un usuario correctamente | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-152:shouldCreateAdminUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/auth/AuthServiceTests.java) | Verifica que se crea un usuario administrador | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-153:shouldCreatePlayerUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/auth/AuthServiceTests.java) | Verifica que se crea un usuario jugador | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-154:shouldFindAll](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que un usuario administrador puede obtener todos los usuarios del sistema | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-155:shouldFindAllWithAuthority](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que un usuario administrador puede obtener todos los usuarios del sistema por autoridad | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-156:shouldNotFindAllWithAuthority](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que un usuario no  administrador puede obtener todos los usuarios del sistema por autoridad | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-157:shouldFindAllAuths](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Asegura que se pueden obtener una lista de todas las autoridades del sistema | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-158:shouldReturnUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Asegura que un usuario administrador puede obtener la información de cualquier usuario | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-159:shouldReturnOwnUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Asegura que un usuario puede obtener la propia información de su usuario | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-160:shouldNotReturnUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Asegura que un usuario jugador no puede obtener la información de otro usuario | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-161:shouldCreateUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Asegura que un usuario administrador puede crear un nuevo usuario | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-162:shouldNotCreateUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Asegura que un usuario jugador no puede crear un nuevo usuario | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-163:shouldUpdateUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Asegura que un usuario administrador puede actualizar la información de cualquier usuario | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-164:shouldReturnNotFoundUpdateUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Asegura que no se puede actualizar la información de un usuario que no existe en el sistema | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-165:shouldDeleteOtherUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que un usuario administrador puede borrar a otro usuario | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-166:shouldNotDeleteOtherUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que un usuario no administrador no puede borrar a otro usuario | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-167:shouldNotDeleteLoggedUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que un usuario administrador no puede borrarse a sí mismo | Implementada | Unitaria en backend |
| HU-(ISSUE#285): Administrar usuarios | [UTB-168:shouldReturnNotFoundDeleteUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que un usuario administrador no puede borrarse a un usuario que no existe en el sistema | Implementada | Unitaria en backend |
| HU-(ISSUE#286): Iniciar sesión | [UTB-169:shouldFindByName](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/AuthoritiesRepositoryTests.java) | Verifica que el sistema encuentra por nombre una autoridad determinada | Implementada | Unitaria en backend |
| HU-(ISSUE#286): Iniciar sesión | [UTB-170:shouldNotFindByName](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/AuthoritiesRepositoryTests.java) | Verifica que el sistema no encuentra por nombre una autoridad determinada | Implementada | Unitaria en backend |
| HU-(ISSUE#286): Iniciar sesión | [UTB-171:shouldFindAllAuthorities](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/AuthoritiesServiceTests.java) | Verifica que se obtienen todas las autoridades | Implementada | Unitaria en backend |
| HU-(ISSUE#286): Iniciar sesión | [UTB-172:shouldFindAuthoritiesByAuthority](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/AuthoritiesServiceTests.java) | Asegura que se encuentra una autoridad por su nombre | Implementada | Unitaria en backend |
| HU-(ISSUE#286): Iniciar sesión | [UTB-173:shouldNotFindAuthoritiesByIncorrectAuthority](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/AuthoritiesServiceTests.java) | Asegura que no se encuentra una autoridad por su nombre | Implementada | Unitaria en backend |
| HU-(ISSUE#286): Iniciar sesión | [UTB-174:shouldAuthenticateUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/auth/AuthControllerTests.java) | Verifica que un usuario ha podido iniciar sesión | Implementada | Unitaria en backend |
| HU-(ISSUE#286): Iniciar sesión | [UTB-175:shouldValidateToken](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/auth/AuthControllerTests.java) | Asegura que el token del usuario es válido | Implementada | Unitaria en backend |
| HU-(ISSUE#286): Iniciar sesión | [UTB-176:shouldNotValidateToken](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/auth/AuthControllerTests.java) | Verifica que el token del usuario no es válido | Implementada | Unitaria en backend |
| HU-(ISSUE#287): Cerrar sesión | [UTB-177:shouldLogOutUser](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/auth/AuthControllerTests.java) | Asegura que un usuario ha podido cerrar sesión exitosamente | Implementada | Unitaria en backend |
| HU-(ISSUE#287): Cerrar sesión | [UTB-178:shouldNotLogOutUserOtherThanYours](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/auth/AuthControllerTests.java) | Asegura que un usuario no puede cerrar la sesión de otro usuario | Implementada | Unitaria en backend |

#### 5.2.1 Matriz de trazabilidad del módulo social

| Historia de Usuario | Prueba | Descripción | Estado |Tipo |
|---------------------|--------|-------------|--------|--------|
| HU-(ISSUE#204): Enviar solicitud de amistad | [UTB-179:shouldAddFriendRequest](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que se ha enviado una solicitud de amistad. | Implementada | Unitaria en backend |
| HU-(ISSUE#204): Enviar solicitud de amistad | [UTB-180:shouldNotAddFriendRequest](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que no se puede enviar una solitud de amistad a un usuario con que ya eres amigo. | Implementada | Unitaria en backend |
| HU-(ISSUE#204): Enviar solicitud de amistad | [UTB-181:shouldNotSendFriendRequestToSelf](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que no se puede enviar una solitud de amistad a uno mismo. | Implementada | Unitaria en backend |
| HU-(ISSUE#204): Enviar solicitud de amistad | [UTB-182:shouldCreateFriendRequest](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que se ha enviado una solicitud de amistad. | Implementada | Unitaria en backend |
| HU-(ISSUE#204): Enviar solicitud de amistad | [UTB-183:shouldNotCreateFriendRequest](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que un usuario no puede enviar invitaciones de amistad por otro. | Implementada | Unitaria en backend |
| HU-(ISSUE#205): Gestionar invitaciones de amistad | [UTB-184:shouldFindAllFriendRequests](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que se obtienen todas las invitaciones de amistad. | Implementada | Unitaria en backend |
| HU-(ISSUE#205): Gestionar invitaciones de amistad | [UTB-185:shouldFindAllFriendRequests](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que se obtienen todas las invitaciones de amistad. | Implementada | Unitaria en backend |
| HU-(ISSUE#205): Gestionar invitaciones de amistad | [UTB-186:shouldAcceptFriendRequest](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que se ha aceptado una invitación de amistad. | Implementada | Unitaria en backend |
| HU-(ISSUE#205): Gestionar invitaciones de amistad | [UTB-187:shouldNotAcceptFriendRequest](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que no se ha aceptado una invitación de amistad que no existía previamente. | Implementada | Unitaria en backend |
| HU-(ISSUE#205): Gestionar invitaciones de amistad | [UTB-188:shouldDeleteFriendRequestByEachSideIfTwoUsersBecomeFriends](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que se ha eliminado una invitación de amistad si dos jugadores se hacen  amigos. | Implementada | Unitaria en backend |
| HU-(ISSUE#205): Gestionar invitaciones de amistad | [UTB-189:shouldDeleteFriendRequest](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que se ha rechazado una invitación de amistad. | Implementada | Unitaria en backend |
| HU-(ISSUE#205): Gestionar invitaciones de amistad | [UTB-190:shouldNotDeleteFriendRequest](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que no se ha rechazado una invitación de amistad que no existía previamente. | Implementada | Unitaria en backend |
| HU-(ISSUE#205): Gestionar invitaciones de amistad | [UTB-191:shouldFindAllFriendRequests](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que se obtienen todas las invitaciones de amistad. | Implementada | Unitaria en backend |
| HU-(ISSUE#205): Gestionar invitaciones de amistad | [UTB-192:shouldNotReturnAllFriendRequests](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica qun jugador no puede obtener las invitaciones de amistad de otro jugador | Implementada | Unitaria en backend |
| HU-(ISSUE#205): Gestionar invitaciones de amistad | [UTB-193:shouldAcceptFriendRequest](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que se ha aceptado una invitación de amistad. | Implementada | Unitaria en backend |
| HU-(ISSUE#205): Gestionar invitaciones de amistad | [UTB-194:shouldNotAcceptFriendRequest](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que un usuario no puede aceptar invitaciones de amistad por otro. | Implementada | Unitaria en backend |
| HU-(ISSUE#205): Gestionar invitaciones de amistad | [UTB-195:shouldDenyFriendRequest](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que se ha rechazado una invitación de amistad. | Implementada | Unitaria en backend |
| HU-(ISSUE#205): Gestionar invitaciones de amistad | [UTB-196:shouldNotDenyFriendRequest](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que un usuario no puede rechazar invitaciones de amistad por otro. | Implementada | Unitaria en backend |
| HU-(ISSUE#201): Gestionar amistades | [UTB-197:shouldFindAllFriends](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que se obtienen todos los amigos de un jugador. | Implementada | Unitaria en backend |
| HU-(ISSUE#201): Gestionar amistades | [UTB-198:shouldFindAllFriends](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que se obtienen todos los amigos de un jugador. | Implementada | Unitaria en backend |
| HU-(ISSUE#201): Gestionar amistades | [UTB-199:shouldDeleteFriend](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que se ha dejado de ser amigo de un jugador. | Implementada | Unitaria en backend |
| HU-(ISSUE#201): Gestionar amistades | [UTB-2O0:shouldNotDeleteFriend](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que no se puede dejar de ser amigo de un jugador si no eran amigos antes. | Implementada | Unitaria en backend |
| HU-(ISSUE#201): Gestionar amistades | [UTB-2O1:shouldFindAllFriendsOfMinePageable](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que se obtienen todos los amigos de un jugador. | Implementada | Unitaria en backend |
| HU-(ISSUE#201): Gestionar amistades | [UTB-2O2:shouldNotReturnAllFriends](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica qun jugador no puede obtener los amigos de otro jugador. | Implementada | Unitaria en backend |
| HU-(ISSUE#201): Gestionar amistades | [UTB-2O3:shouldDeleteFriend](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que se ha dejado de ser amigo de un jugador. | Implementada | Unitaria en backend |
| HU-(ISSUE#201): Gestionar amistades | [UTB-2O4:shouldNotDeleteFriend](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que un usuario no puede borrar amistades por otro usuario. | Implementada | Unitaria en backend |
| HU-(ISSUE#200): Amigos actuales en línea en la página de inicio | [UTB-2O5:shouldFindAllFriendsOnline](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que se obtienen todos los amigos en estado online de un usuario. | Implementada | Unitaria en backend |
| HU-(ISSUE#200): Amigos actuales en línea en la página de inicio | [UTB-2O6:shouldFindAllFriendsOnline](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que se obtienen todos los amigos en estado online de un usuario. | Implementada | Unitaria en backend |
| HU-(ISSUE#200): Amigos actuales en línea en la página de inicio | [UTB-2O7:shouldChangeUserToOnline](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que un jugador ha cambiado su estado a online. | Implementada | Unitaria en backend |
| HU-(ISSUE#200): Amigos actuales en línea en la página de inicio | [UTB-2O8:shouldChangeUserToOffline](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/IsolatedUserServiceTests.java) | Verifica que un jugador ha cambiado su estado a offline. | Implementada | Unitaria en backend |
| HU-(ISSUE#200): Amigos actuales en línea en la página de inicio | [UTB-209:shouldFindAllFriendsOnlineOfMine](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserControllerTests.java) | Verifica que se obtienen todos los amigos en estado online de un usuario. | Implementada | Unitaria en backend |

#### 5.2.1 Matriz de trazabilidad del módulo estadístico
| Historia de Usuario | Prueba | Descripción | Estado |Tipo |
|---------------------|--------|-------------|--------|--------|
| HU-(ISSUE#55): Logros | [UTB-210:shouldFindAll](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementControllerTests.java) | Verifica que se encuentran todos los logros. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-211:shouldFindAchievement](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementControllerTests.java) | Verifica que se encuentra el logro especificado. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-212:shouldReturnNotFoundAchievement](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementControllerTests.java) | Verifica que salta una excepción si no se encuentra el logro especificado. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-213:shouldCreateAchievement](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementControllerTests.java) | Verifica que se crea un logro. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-214:shouldNotCreateAchievement](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementControllerTests.java) | Verifica que no se crea un logro si no eres admin. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-215:shouldUpdateAchievement](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementControllerTests.java) | Verifica que se actualiza un logro. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-216:shouldNotUpdateAchievement](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementControllerTests.java) | Verifica que no se actualiza un logro si no eres admin. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-217:shouldReturnNotfoundUpdateAchievement](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementControllerTests.java) | Verifica que no se puede actualizar un logro que no existe. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-218:shouldDeleteAchievement](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementControllerTests.java) | Verifica que se puede borrar un logro. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-219:shouldNotDeleteAchievement](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementControllerTests.java) | Verifica que no se borra un logro si no eres admin. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-220:shouldGetAchievements](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementServiceTests.java) | Verifica que se encuentran todos los logros. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-221:shouldGetAchievementById](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementServiceTests.java) | Verifica que se puede encontrar un logro especificando su id. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-222:shouldNotGetById](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementServiceTests.java) | Verifica que se obtiene null si se trata de buscar un id que no está asociado a ningún logro. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-223:shouldGetAchievementByName](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementServiceTests.java) | Verifica que se puede encontrar un logro especificando su nombre. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-224:shouldNotGetByName](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementServiceTests.java) | Verifica que se obtiene null si se trata de buscar un nombre que no está asociado a ningún logro. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-225:shouldSaveAchievement](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementServiceTests.java) | Verifica que se puede guardar un logro. | Implementada | Unitaria en backend |
| HU-(ISSUE#55): Logros | [UTB-226:shouldDeleteAchievement](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementServiceTests.java) | Verifica que se puede borrar un logro. | Implementada | Unitaria en backend |
| HU-(ISSUE#269): Módulo estadístico | [UTB-227:shouldGetGlobalStatistics](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/GlobalStatisticsRestControllerTests.java) | Verifica que se pueden obtener las estadísticas globales. | Implementada | Unitaria en backend |
| HU-(ISSUE#269): Módulo estadístico | [UTB-228:shouldFindGlobalStatistics](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/AchievementServiceTests.java) | Verifica que se pueden encontrar las estadísticas globales. | Implementada | Unitaria en backend |
| HU-(ISSUE#269): Módulo estadístico | [UTB-229:shouldFindMaxMatchesPlayedByPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Asegura que se obtiene el número máximo de partidas jugadas por un determinado jugador. | Implementada | Unitaria en backend |
| HU-(ISSUE#269): Módulo estadístico | [UTB-230:shouldFindPlayersThatPlayedMoreMatches](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Asegura que se obtienen los jugadores que han jugado más partidas. | Implementada | Unitaria en backend |
| HU-(ISSUE#269): Módulo estadístico | [UTB-231:shouldFindMaxMatchesWonByPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/statistics/user/UserRepositoryTests.java) | Verifica que se obtiene el número máximo de partidas ganadas por un determinado jugador. | Implementada | Unitaria en backend |
| HU-(ISSUE#269): Módulo estadístico | [UTB-232:shouldFindPlayersThatWonMoreMatches](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que se obtienen los jugadores que han ganado más partidas. | Implementada | Unitaria en backend |
| HU-(ISSUE#269): Módulo estadístico | [UTB-233:shouldFindMaxCardsPlacedByPlayer](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Asegura que se obtiene el número máximo de cartas colocadas por un determinado jugador. | Implementada | Unitaria en backend |
| HU-(ISSUE#269): Módulo estadístico | [UTB-234:shouldFindPlayersThatPlacedMoreCards](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Asegura que se obtienen los jugadores que han colocado más cartas. | Implementada | Unitaria en backend |
| HU-(ISSUE#269): Módulo estadístico | [UTB-235:shouldFindTotalPlayTimeByPlayers](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que se obtiene el tiempo total de juego de todos los jugadores. | Implementada | Unitaria en backend |
| HU-(ISSUE#269): Módulo estadístico | [UTB-236:shouldFindMaxPlayTimeByPlayers](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que se obtiene el tiempo máximo jugado de entre todos los jugadores. | Implementada | Unitaria en backend |
| HU-(ISSUE#269): Módulo estadístico | [UTB-237:shouldFindPlayersThatPlayedMoreTime](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Asegura que se obtienen los jugadores que han jugado más tiempo. | Implementada | Unitaria en backend |
| HU-(ISSUE#269): Módulo estadístico | [UTB-238:shouldFindMinTimeByPlayerInOneMatch](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que se puede obtiene el mínimo tiempo de juego de entre todos los jugadores y partidas. | Implementada | Unitaria en backend |
| HU-(ISSUE#269): Módulo estadístico | [UTB-239:shouldFindPlayersThatPlayedFaster](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que se obtienen los jugadores cuyo tiempo de juego ha sido el mínimo. | Implementada | Unitaria en backend |
| HU-(ISSUE#269): Módulo estadístico | [UTB-240:shouldFindOrderByMatchesPlayedDesc](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Asegura que se obtienen los jugadores en orden descendente según el número de partidas jugadas. | Implementada | Unitaria en backend |
| HU-(ISSUE#269): Módulo estadístico | [UTB-241:shouldFindOrderByMatchesWonDesc](../../src/test/java/es/us/dp1/l2_03_24_25/endofline/user/UserRepositoryTests.java) | Verifica que se obtienen los jugadores en orden descendente según el número de partidas ganadas. | Implementada | Unitaria en backend |


### 5.3 Matriz de Trazabilidad entre Pruebas e Historias de Usuario

| Prueba             | HU-(ISSUE#33) | HU-(ISSUE#34) | HU-(ISSUE#35) | HU-(ISSUE#36) | HU-(ISSUE#37) | HU-(ISSUE#38) | HU-(ISSUE#39) | HU-(ISSUE#40) | HU-(ISSUE#41) | HU-(ISSUE#42) | HU-(ISSUE#43) | HU-(ISSUE#44)  | HU-(ISSUE#203) |   HU-(ISSUE#274) |  HU-(ISSUE#275) |  HU-(ISSUE#276) |  HU-(ISSUE#277) |  HU-(ISSUE#278) |  HU-(ISSUE#279) |  HU-(ISSUE#280) |  HU-(ISSUE#281) | HU-(ISSUE#285) | HU-(ISSUE#286) | HU-(ISSUE#287) | HU-(ISSUE#291) | HU-(ISSUE#304) | HU-(ISSUE#305) |
|--------------------|-------|-------|-------|-------|-------|------|------|------|------|------|------|------|------|------|------|------|------|------|------|------|------|------|------|------|------|------|------|
| UTB-1:shouldCreateMatch                                           | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  | 
| UTB-2:shouldNotCreateMatch                                        | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  | 
| UTB-3:shouldNotCreateMatchIfAlreadyInAMatch                       | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  | 
| UTB-4:shouldInitializeMatch                                       | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  | 
| UTB-5:shouldNotInitializeMatch                                    | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  | 
| UTB-6:shouldSaveMatch                                             | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-7:shouldDeleteMatch                                           |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-8:shouldDeleteMatch                                           |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-9:deletePlayerFromMatch                                       |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-10:shouldRemovePlayerFromMatch                                |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-11:shouldRemovePlayerFromStartedMatch                         |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-12:shouldNotDeleteOtherPlayerFromNotFoundMatch                |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-13:shouldNotDeleteOtherNotFoundPlayerFromMatch                |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-14:shouldNotRemovePlayerFromMatch                             |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-15:shouldFindWaiting                                          |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-16:shouldFindWatchable                                        |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-17:shouldFindAllByFilter                                      |  |  |  |  | X| X|  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |
| UTB-18:shouldFindMatchById                                        |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  | 
| UTB-19:shouldFindMatchById                                        |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  | 
| UTB-20:shouldReturnNotFoundMatchById                              |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  | 
| UTB-21:shouldNotFindMatchById                                     |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  | 
| UTB-22:shouldFindMatchesOfUser                                    |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |
| UTB-23:shouldFindMatchesOfUser                                    |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |
| UTB-24:shouldFindCurrentMatchOfPlayer                             |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-25:shouldNotCurrentMatchOfPlayer                              |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-26:shouldSpectateMatchBeingAdmin                              |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-27:shouldSpectateMatchBeingPlayer                             |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-28:shouldSpectateMatchBeingFriend                             |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-29:shouldNotSpectateMatch                                     |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-30:shouldCheckUserCanBeInMatch                                |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-31:shouldUpdateNewTurn                                        |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-32:shouldAddNewPlayer                                         |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  | 
| UTB-33:shouldAddNewPlayer                                         |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  | 
| UTB-34:shouldNotAddNewPlayerNotAllowed                            |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  | 
| UTB-35:shouldNotAddNewPlayerNotFound                              |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  | 
| UTB-36:shouldNotAddNewPlayerToNotWaitingMatch                     |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  | 
| UTB-37:shouldNotAddNewPlayer                                      |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  | 
| UTB-38:shouldStartMatch                                           |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-39:shouldStartMatch                                           |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-40:shouldNotStartMatch                                        |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-41:shouldNotStartIncompleteMatch                              |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-42:shouldNotStartIncompleteCooperativeMatch                   |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-43:shouldNotStartStartedMatch                                 |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-44:shouldDeleteOwnPlayerFromMatch                             |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-45:shouldKickPlayerFromMatch                                  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-46:shouldFindAllCardsPlacedOfMatch                            |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-47:shouldFindAllCardsNotPlacedOfMatch                         |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-48:shouldFindAllCardsPlacedOfPlayer                           |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-49:shouldFindAllCardsNotPlacedOfPlayer                        |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-50:shouldFindNumberOfCardsNotPlacedOfPlayer                   |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-51:shouldGetLastCardPlaced                                    |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-52:shouldPenultimateCardPlaced                                |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-53:shouldGetAllPlacedCardsOfMatch                             |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-54:shouldGetAllNotPlacedCardsOfMatch                          |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-55:shouldGetAllPlacedCardsOfPlayer                            |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-56:shouldGetAllNotPlacedCardsOfPlayer                         |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-57:shouldGetAllCardsOfPlayer                                  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |
| UTB-58:shouldSaveCard                                             |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |
| UTB-59:shouldNotValidateTurnBecauseYouPlacedMoreCardsThanAllowed  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-60:shouldNotValidateTurnBecauseYouDoNotOwnTheseCards          |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-61:shouldNotValidateTurn                                      |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-62:shouldNotValidateTurnBecauseYouHaveNotPlacedEnoughCards    |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-63:shouldValidateTurn                                         |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-64:shouldChargeHand                                           |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-65:shouldCreateInitialHandCard                                |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-66:shouldCreateNewCard                                        |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-67:shouldGetImpossiblePositions                               |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-68:shouldGetImpossiblePositionsCooperative                    |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-69:shouldCreateInitialCards                                   |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-70:shouldChangeFirstCards                                     |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  | 
| UTB-71:shouldNotChangeFirstCardsTwice                             |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  | 
| UTB-72:shouldNotChangeFirstCards                                  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  | 
| UTB-73:shouldFindAll                                              |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-74:shouldFindAll                                              |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-75:shouldFindStarted                                          |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-76:searchAllCardsInHandOfMatch                                |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-77:serachAllCardsPlacedOfMatch                                |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-78:searchAllCardsInHandOfPlayerInMatch                        |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-79:searchAllCardsPlacedOfPlayerInMatch                        |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-80:shouldChangeFirstCards                                     |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  | 
| UTB-81:shouldNotChangeFirstCardsOfOtherUser                       |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  | 
| UTB-82:makeValidTurn                                              |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-83:makeInvalidTurnNoPrivileges                                |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-84:makeInvalidTurnBadTurn                                     |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-85:shouldGetAllCommentsOfMatch                                |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  | 
| UTB-86:shouldAddComment                                           |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  | 
| UTB-87:shouldGetAllCommentsOfMatch                                |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  | 
| UTB-88:shouldAddComment                                           |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  | 
| UTB-89:shouldNotAddComment                                        |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  | 
| UTB-90:shouldSaveState                                            |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-91:shouldStartTurnOfPlayer                                    |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-92:shouldNotStartTurnOfPlayer                                 |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-93:shouldSaveServiceOfPlayerInMatch                           |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-94:shouldGetTurnOfPlayer                                      |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-95:shouldNotGetTurnOfPlayer                                   |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-96:shouldOrderPlayersForRoundNumberGreaterThanOne             |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-97:shouldOrderPlayersForInitialRound                          |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-98:shouldFinishMatch                                          |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-99:shouldFinishMatchWithNoWinners                             |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-100:shouldFinishMatchInCooperative                            |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-101:shouldFinishMatchInCooperativeWithOneWinner               |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |
| UTB-102:shouldFinishMatchInCooperativeWithNoWinners               |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-103:shouldMarkLoserFromMatch                                  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-104:shouldNotMarkLoserFromMatch                               |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-105:shouldMarkLoserFromMatchExited                            |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-106:shouldCheckGameOver                                       |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-107:shouldCheckFinishMatch                                    |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-108:shouldCheckPossiblePositions                              |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-109:shouldCheckPossiblePositionsForCooperative                |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-110:shouldValidateSelectedEnergy                              |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-111:shouldValidateSelectedEnergyIfBrake                       |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-112:shouldNotValidateSelectedEnergy                           |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-113:shouldFindStateOfPlayerInMatch                            |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-114:shouldNotFindStateOfPlayerInMatch                         |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-115:shouldUseEnergy                                           |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-116:shouldNotUseEnergyNotTheUser                              |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |
| UTB-117:shouldNotUseEnergyBeforeRoundTwo                          |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |
| UTB-118:shouldNotUseEnergyOutOfTurn                               |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-119:shouldNotUseEnergyNotEnoughEnergy                         |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-120:shouldNotUseEnergyTwoTimes                                |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |
| UTB-121:shouldNotUseEnergyNonExistentEnergy                       |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |
| UTB-122:shouldNotUseEnergyReverseNorJumpTeammate                  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |
| UTB-123:checkTimeHasPassed                                        |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-124:checkTimeHasBarelyPassed                                  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 
| UTB-125:shouldUpdateOwnUser                                       |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-126:shouldNotUpdateUser                                       |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-127:shouldReturnBadRequestToUpdateUser                        |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-128:shouldRegisterUser                                        |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|
| UTB-129:shouldNotRegisterUserWithExistingUsername                 |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|
| UTB-130:shouldFindAll                                             |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-131:shouldFindUserByUsername                                  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-132:shouldNotFindUserByUsername                               |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-133:shouldFindUserById                                        |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-134:shouldNotFindUserById                                     |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-135:shouldFindAllByAuthority                                  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-136:shouldNotFindAllByAuthority                               |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-137:shouldFindCurrentUser                                     |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-138:shouldNotFindCorrectCurrentUser                           |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-139:shouldNotFindAuthenticated                                |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-140:shouldFindAllUsers                                        |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-141:shouldFindAllUsersByPage                                  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-142:shouldFindUsersByUsername                                 |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-143:shouldFindSingleUser                                      |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-144:shouldNotFindSingleUserWithBadID                          |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-145:shouldExistUser                                           |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-146:shouldNotExistUser                                        |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-147:shouldUpdateUser                                          |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-148:shouldNotUpdateUserWithAnExistingUsername                 |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-149:shouldInsertUser                                          |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-150:shouldDeleteUser                                          |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-151:shouldCreateAdminUser                                     |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-152:shouldCreatePlayerUser                                    |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-153:shouldFindAll                                             |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-154:shouldFindAllWithAuthority                                |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-155:shouldNotFindAllWithAuthority                             |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-156:shouldFindAllAuths                                        |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-157:shouldReturnUser                                          |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-158:shouldReturnOwnUser                                       |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-159:shouldNotReturnUser                                       |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-160:shouldCreateUser                                          |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-161:shouldNotCreateUser                                       |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-162:shouldUpdateUser                                          |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-163:shouldReturnNotFoundUpdateUser                            |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-164:shouldDeleteOtherUser                                     |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-165:shouldNotDeleteOtherUser                                  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-166:shouldNotDeleteLoggedUser                                 |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-167:shouldReturnNotFoundDeleteUser                            |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  |  |
| UTB-168:shouldFindByName                                          |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  | 
| UTB-169:shouldNotFindByName                                       |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  | 
| UTB-170:shouldFindAllAuthorities                                  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  | 
| UTB-171:shouldFindAuthoritiesByAuthority                          |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  | 
| UTB-172:shouldNotFindAuthoritiesByIncorrectAuthority              |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  | 
| UTB-173:shouldAuthenticateUser                                    |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  | 
| UTB-174:shouldValidateToken                                       |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  | 
| UTB-175:shouldNotValidateToken                                    |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  |  | 
| UTB-176:shouldLogOutUser                                          |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  | 
| UTB-177:shouldNotLogOutUserOtherThanYours                         |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | X|  |  |  | 

#### 5.3.1. Matriz de Trazabilidad entre Pruebas e Historias de Usuario del módulo social

| Prueba             | HU-(IISUE#204) | HU-(ISSUE#205) | HU-(ISSUE#201) | HU-(ISSUE#200) |
|--------------------|-------|-------|-------|-------|
| UTB-178:shouldAddFriendRequest                                      |X| | | |
| UTB-179:shouldNotAddFriendRequest                                   |X| | | |
| UTB-180:shouldNotSendFriendRequestToSelf                            |X| | | |
| UTB-181:shouldCreateFriendRequest                                   |X| | | |
| UTB-182:shouldNotCreateFriendRequest                                |X| | | |
| UTB-183:shouldFindAllFriendRequests                                 | |X| | |
| UTB-184:shouldFindAllFriendRequests                                 | |X| | |
| UTB-185:shouldAcceptFriendRequest                                   | |X| | |
| UTB-186:shouldNotAcceptFriendRequest                                | |X| | |
| UTB-187:shouldDeleteFriendRequestByEachSideIfTwoUsersBecomeFriends  | |X| | |
| UTB-188:shouldDeleteFriendRequest                                   | |X| | |
| UTB-189:shouldNotDeleteFriendRequest                                | |X| | |
| UTB-190:shouldFindAllFriendRequests                                 | |X| | |
| UTB-191:shouldNotReturnAllFriendRequests                            | |X| | |
| UTB-192:shouldAcceptFriendRequest                                   | |X| | |
| UTB-193:shouldNotAcceptFriendRequest                                | |X| | |
| UTB-194:shouldDenyFriendRequest                                     | |X| | |
| UTB-195:shouldNotDenyFriendRequest                                  | |X| | |
| UTB-196:shouldFindAllFriends                                        | | |X| |
| UTB-197:shouldFindAllFriends                                        | | |X| |
| UTB-198:shouldDeleteFriend                                          | | |X| |
| UTB-199:shouldNotDeleteFriend                                       | | |X| |
| UTB-200:shouldFindAllFriendsOfMinePageable                          | | |X| |
| UTB-201:shouldNotReturnAllFriends                                   | | |X| |
| UTB-202:shouldDeleteFriend                                          | | |X| |
| UTB-203:shouldNotDeleteFriend                                       | | |X| |
| UTB-204:shouldFindAllFriendsOnline                                  | | | |X|
| UTB-205:shouldChangeUserToOnline                                    | | | |X|
| UTB-206:shouldChangeUserToOffline                                   | | | |X|
| UTB-207:shouldFindAllFriendsOnlineOfMine                            | | | |X|

#### 5.3.1. Matriz de Trazabilidad entre Pruebas e Historias de Usuario del módulo estadístico

| Prueba             | HU-(IISUE#55) | HU-(ISSUE#269)
|--------------------|-------|-------|
| UTB-208:shouldFindAll                                               |X| |
| UTB-209:shouldFindAchievement                                       |X| |
| UTB-210:shouldReturnNotFoundAchievement                             |X| |
| UTB-211:shouldCreateAchievement                                     |X| |
| UTB-212:shouldNotCreateAchievement                                  |X| |
| UTB-213:shouldUpdateAchievement                                     |X| |
| UTB-214:shouldNotUpdateAchievement                                  |X| |
| UTB-215:shouldReturnNotfoundUpdateAchievement                       |X| |
| UTB-216:shouldDeleteAchievement                                     |X| |
| UTB-217:shouldNotDeleteAchievement                                  |X| |
| UTB-218:shouldGetAchievements                                       |X| |
| UTB-219:shouldGetAchievementById                                    |X| |
| UTB-220:shouldNotGetById                                            |X| |
| UTB-221:shouldGetAchievementByName                                  |X| |
| UTB-222:shouldNotGetByName                                          |X| |
| UTB-223:shouldSaveAchievement                                       |X| |
| UTB-224:shouldDeleteAchievement                                     |X| |
| UTB-225:shouldGetGlobalStatistics                                   | |X|
| UTB-226:shouldFindGlobalStatistics                                  | |X|
| UTB-227:shouldFindMaxMatchesPlayedByPlayer                          | |X|
| UTB-228:shouldFindPlayersThatPlayedMoreMatches                      | |X|
| UTB-229:shouldFindMaxMatchesWonByPlayer                             | |X|
| UTB-230:shouldFindPlayersThatWonMoreMatches                         | |X|
| UTB-231:shouldFindMaxCardsPlacedByPlayer                            | |X|
| UTB-232:shouldFindPlayersThatPlacedMoreCards                        | |X|
| UTB-233:shouldFindTotalPlayTimeByPlayers                            | |X|
| UTB-236:shouldFindMaxPlayTimeByPlayers                              | |X|
| UTB-237:shouldFindPlayersThatPlayedMoreTime                         | |X|
| UTB-238:shouldFindMinTimeByPlayerInOneMatch                         | |X|
| UTB-239:shouldFindPlayersThatPlayedFaster                           | |X|
| UTB-240:shouldFindOrderByMatchesPlayedDesc                          | |X|
| UTB-241:shouldFindOrderByMatchesWonDesc                             | |X|


## 6. Criterios de Aceptación

- Todas las pruebas unitarias deben pasar con éxito antes de la entrega final del proyecto.
- La cobertura de código debe ser al menos del 70%.
- No debe haber fallos críticos en las pruebas de integración y en la funcionalidad.

## 7. Conclusión

Este plan de pruebas establece la estructura y los criterios para asegurar la calidad del software desarrollado. Es responsabilidad del equipo de desarrollo y pruebas seguir este plan para garantizar la entrega de un producto funcional y libre de errores.
