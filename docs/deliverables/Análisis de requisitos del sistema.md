# Documento de análisis de requisitos del sistema

_Esta es una plantilla que sirve como guía para realizar este entregable. Por favor, mantén las mismas secciones y los contenidos que se indican para poder hacer su revisión más ágil._ 

## Introducción

_En esta sección debes describir de manera general cual es la funcionalidad del proyecto a rasgos generales. ¿Qué valor puede aportar? ¿Qué objetivos pretendemos alcanzar con su implementación? ¿Cuántos jugadores pueden intervenir en una partida como máximo y como mínimo? ¿Cómo se desarrolla normalmente una partida?¿Cuánto suelen durar?¿Cuando termina la partida?¿Cuantos puntos gana cada jugador o cual es el criterio para elegir al vencedor?_

[Enlace al vídeo de explicación de las reglas del juego / partida jugada por el grupo](http://youtube.com)

## Tipos de Usuarios / Roles

< Nombre Rol >: < Breve descripción del rol >

_Ej1: Propietario: Dueño de una o varias mascota que viene a la clínica para mantenerla sana y cuidar de su salud._

_Ej2: Veterinario: Profesional de la salud animal con titulación universitaria homologada, está registrado en la clínica y se encarga de realizar diagnósticos y recetar tratamientos. Además mantiene actualizado el vademécum._

_Ej3: Administrador: Dueño de la clínica que se encarga de dar de alta veterinarios y gestionar la información registrada en la aplicación de la clínica._



## Historias de Usuario

A continuación se definen  todas las historias de usuario a implementar:
_Os recomentamos usar la siguiente plantilla de contenidos que usa un formato tabular:_
 ### HU-(ISSUE#ID): Nombre ([Enlace a la Issue asociada a la historia de usuario]()
|Descripción de la historia siguiendo el esquema:  "Como <rol> quiero que el sistema <funcionalidad>  para poder <objetivo/beneficio>."| 
|-----|
|Mockups (prototipos en formato imagen de baja fidelidad) de la interfaz de usuario del sistema|
|Decripción de las interacciones concretas a realizar con la interfaz de usuario del sistema para lleva a cabo la historia. |



## Diagrama conceptual del sistema
_En esta sección debe proporcionar un diagrama UML de clases que describa el modelo de datos a implementar en la aplicación. Este diagrama estará anotado con las restricciones simples (de formato/patrón, unicidad, obligatoriedad, o valores máximos y mínimos) de los datos a gestionar por la aplicación. _

_Recuerde que este es un diagrama conceptual, y por tanto no se incluyen los tipos de los atributos, ni clases específicas de librerías o frameworks, solamente los conceptos del dominio/juego que pretendemos implementar_
Ej:

```mermaid
classDiagram

    class User {
        id
        username
        password
    }

    class Authority {
        id
        authority
    }

    Authority "1" -- "0..n" User

    class Match {
        id
        matchName
        startDate
        endDate
        status
        gamemode
    }

    Match "0..n" -- "1" Board

    class Player {
        matchesWon
    }

    Player "1..8" -- "1" Match : playerOf
    User <|-- Player
    Player "1" -- "0..n" Match : winnerOf
    Player "1" -- "0..n" Match : creatorOf

    class Board {
        id
        size
    }

    class Turn {
        id
        energy
    }

    Turn "0..n" -- "1" Match
    Turn "0..n" -- "1" Player

    class Hand {
        id
    }

    Hand "1" -- "1" Turn

    class Card {
        id
        value
        input
        outputs
    }

    Card "1..n" -- "1" Hand
```
_Si vuestro diagrama se vuelve demasiado complejo, siempre podéis crear varios diagramas para ilustrar todos los conceptos del dominio. Por ejemplo podríais crear un diagrama para cada uno de los módulos que quereis abordar. La única limitación es que hay que ser coherente entre unos diagramas y otros si nos referimos a las mismas clases_

_Puede usar la herramienta de modelado que desee para generar sus diagramas de clases. Para crear el diagrama anterior nosotros hemos usado un lenguaje textual y librería para la generación de diagramas llamada Mermaid_

_Si deseais usar esta herramienta para generar vuestro(s) diagramas con esta herramienta os proporcionamos un [enlace a la documentación oficial de la sintaxis de diagramas de clases de _ermaid](https://mermaid.js.org/syntax/classDiagram.html)_

## Reglas de Negocio

### R1 – _Login_ obligatorio
Es necesario iniciar sesión para jugar.

### R2 – Mínimo dos jugadores en multijugador
Cuando se trata de crear una partida en multijugador, debe de haberse unido al menos otro jugador para empezarla. También, si durante una partida ya empezada hay dos jugadores y uno de ellos se sale, la partida terminaría como victoria para el contrario.

### R3 – Solo se puede entrar en partidas sin empezar e incompletas
Si en la lista de partidas hay alguna que haya empezado y/o cuyo número de jugadores haya llegado al máximo, el jugador no podrá unirse a dicha partida.

### R4 – No hay partida sin su creador
Si el creador de la partida se sale de la partida, la partida termina.

### R5 – Tiempo límite
Cada turno no puede durar más de un tiempo límite (1 minuto). Si el jugador no ha actuado en ese tiempo, perderá automáticamente la partida.

### R6 - Colocación de cartas
En el primer turno, cada jugador colocará una sola carta. Durante el resto de la partida, colocarán dos por turno. Una vez colocadas, el jugador no podrá cambiarlas de lugar y terminará su turno. Además, las cartas no pueden ser colocadas en cualquier lugar: deben de continuar el camino del propio jugador.

### R7 – Energía límite
Cada partida comienza con 3 contadores de energía para cada jugador. Cada vez que se usa un _power-up_, desciende en 1 el número de contadores. Si se gastan los 3 contadores, no podrá usarse ningún _power-up_ durante el resto de la partida.
