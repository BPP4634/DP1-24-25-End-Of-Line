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

Issue | Nombre | Enlace a github | Descripción | Mockup | Instrucciones
----- | ------ | --------------- | ----------- | ------ | --------------
HU-(ISSUE#33) | Crear una partida | https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/33 | Como creador de la partida quiero crear una nueva partida para poder jugar. | ![](https://i.imgur.com/GPQYO0Y.jpeg) | Para su implementación será necesario un menú desplegable en la pantalla principal del juego desde donde el creador establezca el modo de juego. A su vez una vez elegido el modo, aparecerá una casilla en la que tendrá que seleccionar el número de jugadores de la partida. A continuación, habrá un botón en el que se permita confirmar la creación de la partida con los detalles anteriores. Por último, se enviará al creador a una pantalla a modo de sala de espera. 
HU-(ISSUE#34) | Iniciar una partida | https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/34 | Como creador de la partida quiero arrancar una partida para poder empezar a jugar con los jugadores que se hayan unido a ella. | ![](https://i.imgur.com/EujV9YL.jpeg) | El creador tendrá disponible un botón para comenzar la partida en el momento que quiera, sin necesidad de que se llegue al número de jugadores establecido anteriormente. Asimismo, en esta pantalla se podrá ver el nombre de los jugadores unidos a la partida en cuestión. El tamaño del tablero dependerá del número de jugadores que se hayan unido, no del número de jugadores máximo establecido.
HU-(ISSUE#35) | Eliminar una partida | https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/35 | Como creador de la partida quiero poder eliminar la partida creada para poder cancelar el juego. | ![](https://i.imgur.com/dy7o7iU.jpeg) | Tras crear una partida, el creador podrá cancelar esta misma con un botón que para el creador será el mismo que el de salir de los jugadores que se unan. Este botón estará situado junto con el botón de comenzar la partida. De esta forma, con este botón podrá dejar de jugar si no quiere.
HU-(ISSUE#36) | Expulsar a otro jugador | https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/36 | Como creador quiero poder expulsar a cualquier jugador que yo quiera antes de comenzar la partida. | ![](https://i.imgur.com/1IMZJXC.jpeg) | Mientras se espera a que se unan el número de jugadores necesarios para que el creador de la partida pueda arrancar esta, estará disponible un botón a la derecha de cada jugador para expulsarlo de la partida. Esta función solo estará para el creador de la partida.
HU-(ISSUE#37) | Visualizar partidas jugadas | https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/37 | Como jugador quiero visualizar el listado de partidas que he jugado para saber qué partidas he jugado. | ![](https://i.imgur.com/l5mU0Wg.jpeg) | Para la implementación de esta funcionalidad, en el menú principal superior de la pantalla habrá una sección de “partidas jugadas”. En ella, cada jugador podrá ver un listado con las partidas que en el pasado ha jugado y creado. Cada casilla de cada partida incluirá un número identificador de dicha partida y una etiqueta para saber si el jugador la jugó o la creó.
HU-(ISSUE#38) | Visualizar partidas activas en el momento | https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/38 | Como jugador quiero visualizar el listado de partidas creadas en ese momento para poder unirme a la partida que quiera. | ![](https://i.imgur.com/DfUBzKR.png) | Cada jugador podrá ver un listado de todas las partidas creadas actualmente en la pantalla principal del juego y podrá elegir a cuál unirse pulsando sobre la fila que contendrá toda la información de la partida. El jugador no podrá unirse a una partida ya comenzada o que haya llegado al máximo número de jugadores posible.
HU-(ISSUE#39) | Salir de la partida | https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/39 | Como jugador quiero salir de la partida cuando quiera para poder dejar de jugar. | ![](https://i.imgur.com/z6YDgx9.jpeg) | Una vez se esté en la pantalla de juego, cada jugador tendrá disponible un botón para abandonar la sesión de la partida. Si un jugador abandonase una partida de solo 2 jugadores, esta acabaría automáticamente; mientras que si es de más de 2 jugadores continuaría eliminando de la partida al usuario que se ha salido. No obstante, si el jugador que sale de la partida es el creador de esta, la partida acabará para todos los demás jugadores.
HU-(ISSUE#40) | Ver tiempo transcurrido | https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/40 | Como jugador quiero poder ver cuánto tiempo ha transcurrido en la partida. | ![](https://i.imgur.com/6bIQJc6.jpeg) | En cualquier modo de juego existirá un contador en la parte superior de la pantalla para poder saber cuánto tiempo lleva desarrollándose la partida. Este contador incluirá la información de horas, minutos y segundos.
HU-(ISSUE#41) | Ver tiempo restante del turno | https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/41 | Como jugador quiero poder ver el tiempo restante en mi turno. | ![](https://i.imgur.com/LF2Zz9m.jpeg) | En multijugador, cada jugador podrá ver durante su turno cuánto tiempo le queda restante para actuar (en segundos). Si este tiempo termina antes de que el jugador juegue sus cartas, perderá la partida automáticamente.
HU-(ISSUE#42) | Usar cartas | https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/42 | Como jugador quiero poder usar las cartas de mi mano libremente. | ![](https://i.imgur.com/1R30ooz.jpeg) | Al inicio de la fase de acción, cada jugador podrá (según el orden dado) hacer click en una de las cartas de su mano y luego en una de las posiciones que aparecen resaltadas en el tablero. Antes de colocarla en el tablero puede pulsar otra carta en la mano para colocar esta en vez de la anteriormente seleccionada (en caso de que el jugador se hubiera confundido al seleccionar la carta, o simplemente haya decidido jugar otra mejor). Una vez colocada en el tablero, no podrá cambiarla de posición ni poner una carta distinta en su lugar.
HU-(ISSUE#43) | Usar energías | https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/43 | Como jugador quiero poder utilizar la energía libremente cuando sea posible. | ![](https://i.imgur.com/tUBuJ6S.jpeg) | Durante el turno de un jugador, este podrá pulsar su carta de energía. Al hacerlo, si su energía es mayor que 0, se desplegará un menú con los cuatro power-ups del juego (acelerón, frenazo, marcha atrás y gas extra). Al seleccionarlo, hará uso de dicho power-up y bajará en 1 el número de energía que tuviese.
HU-(ISSUE#44) | Controlar partidas | https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/44 | Como administrador quiero ver el listado de partidas en curso para poder controlar el juego. | ![](https://i.imgur.com/DBbd4io.jpeg) | Un usuario con autoridad de administrador podrá acceder mediante el menú principal superior de la pantalla a una sección de “partidas en curso”. En ella, podrá ver un listado con las partidas que se están jugando en este momento. Cada casilla de cada partida incluirá un número identificador e información del nombre del jugador que ha creado la partida y pulsando sobre la partida le aparecerá un menú parecido al del lobby antes de la partida donde verá a los jugadores que hay en ella.


## Diagrama conceptual del sistema
_En esta sección debe proporcionar un diagrama UML de clases que describa el modelo de datos a implementar en la aplicación. Este diagrama estará anotado con las restricciones simples (de formato/patrón, unicidad, obligatoriedad, o valores máximos y mínimos) de los datos a gestionar por la aplicación. _

_Recuerde que este es un diagrama conceptual, y por tanto no se incluyen los tipos de los atributos, ni clases específicas de librerías o frameworks, solamente los conceptos del dominio/juego que pretendemos implementar_
Ej:

```mermaid
classDiagram
    note "From Duck till Zebra"
    Animal <|-- Duck
    note for Duck "can fly\ncan swim\ncan dive\ncan help in debugging"
    Animal <|-- Fish
    Animal <|-- Zebra
    Animal : age
    Animal : gender
    class Duck{
        beakColor        
    }
    class Fish{
       sizeInFeet
    }
    class Zebra{
        is_wild
        
    }
```
_Si vuestro diagrama se vuelve demasiado complejo, siempre podéis crear varios diagramas para ilustrar todos los conceptos del dominio. Por ejemplo podríais crear un diagrama para cada uno de los módulos que quereis abordar. La única limitación es que hay que ser coherente entre unos diagramas y otros si nos referimos a las mismas clases_

_Puede usar la herramienta de modelado que desee para generar sus diagramas de clases. Para crear el diagrama anterior nosotros hemos usado un lenguaje textual y librería para la generación de diagramas llamada Mermaid_

_Si deseais usar esta herramienta para generar vuestro(s) diagramas con esta herramienta os proporcionamos un [enlace a la documentación oficial de la sintaxis de diagramas de clases de _ermaid](https://mermaid.js.org/syntax/classDiagram.html)_

## Reglas de Negocio
### R-< X > < Nombre Regla de negocio >
_< Descripción de la restricción a imponer >_

_Ej:_ 
### R1 – Diagnósticos imposibles
El diagnóstico debe estar asociado a una enfermedad que es compatible con el tipo de mascota de su visita relacionada. Por ejemplo, no podemos establecer como enfermedad diagnosticada una otitis cuando la visita está asociada a una mascota que es un pez, porque éstos no tienen orejas ni oídos (y por tanto no será uno de los tipos de mascota asociados a la enfermedad otitis en el vademecum).

…

_Muchas de las reglas del juego se transformarán en nuestro caso en reglas de negocio, por ejemplo, “la carta X solo podrá jugarse en la ronda Y si en la ronda anterior se jugó la carta Z”, o “en caso de que un jugador quede eliminado el turno cambia de sentido”_


