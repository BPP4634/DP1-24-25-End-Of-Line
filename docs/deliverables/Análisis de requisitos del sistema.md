# Documento de análisis de requisitos del sistema



## Introducción

Nuestro juego End of Line es un gran pasatiempo para el entretenimiento de 1 o más personas. Pueden jugar de 1 a 8 jugadores para ser exactos, y dependiendo de esto tendrá una duración u otra: cuantos menos jugadores menos será el tiempo de juego, especulamos que aproximadamente sea la partida de 4 a 5 minutos si son 2 personas, y aumenta más o menos de 1 a 2 minutos su duración por cada persona que se vaya sumando.
Este juego es una competición entre jugadores constante, cada uno estará intentando bloquear el camino de otro mientras que vigila que cualquier otro no le esté tratando de bloquear al mismo tiempo. La partida finalmente acabará cuando haya una sola línea sin ser cerrada en pie (o se acabe el tablero en caso de jugar en solitario), el cual será el ganador de la partida.

[Enlace al vídeo de explicación de las reglas del juego / partida jugada por el grupo](https://youtu.be/hSw0Kfh81pg?si=Gb7KEmOeEQ9k8RRy)


## Tipos de Usuarios / Roles

_Creador de la partida: Persona que se encarga de crear una partida pública._

_Jugador: Persona que se une a una partida de su elección._

_Administrador: Persona con acceso total del juego y con la capacidad de modificar los distintos aspectos de este._


## Historias de Usuario

A continuación se definen  todas las historias de usuario a implementar:
 ### HU-(ISSUE#ID): Nombre ([Enlace a la Issue asociada a la historia de usuario]())
|Descripción de la historia siguiendo el esquema:  "Como <rol> quiero que el sistema <funcionalidad>  para poder <objetivo/beneficio>."| 
|-----|
|Mockups (prototipos en formato imagen de baja fidelidad) de la interfaz de usuario del sistema|
|Decripción de las interacciones concretas a realizar con la interfaz de usuario del sistema para lleva a cabo la historia. |

 ### HU-(ISSUE#33): Crear una partida ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/33))
|Como creador de la partida quiero crear una nueva partida para poder jugar.| 
|-----|
|![](https://i.imgur.com/GPQYO0Y.jpeg)|
|Para su implementación será necesario un menú desplegable en la pantalla principal del juego desde donde el creador establezca el modo de juego. A su vez una vez elegido el modo, aparecerá una casilla en la que tendrá que seleccionar el número de jugadores de la partida. A continuación, habrá un botón en el que se permita confirmar la creación de la partida con los detalles anteriores. Por último, se enviará al creador a una pantalla a modo de sala de espera.|

 ### HU-(ISSUE#34): Iniciar una partida ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/34))
|Como creador de la partida quiero arrancar una partida para poder empezar a jugar con los jugadores que se hayan unido a ella.| 
|-----|
|![](https://i.imgur.com/EujV9YL.jpeg)|
|El creador tendrá disponible un botón para comenzar la partida en el momento que quiera, sin necesidad de que se llegue al número de jugadores establecido anteriormente. Asimismo, en esta pantalla se podrá ver el nombre de los jugadores unidos a la partida en cuestión. El tamaño del tablero dependerá del número de jugadores que se hayan unido, no del número de jugadores máximo establecido.|

 ### HU-(ISSUE#35): Eliminar una partida ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/35))
|Como creador de la partida quiero poder eliminar la partida creada para poder cancelar el juego.| 
|-----|
|![](https://i.imgur.com/dy7o7iU.jpeg)|
|Tras crear una partida, el creador podrá cancelar esta misma con un botón que para el creador será el mismo que el de salir de los jugadores que se unan. Este botón estará situado junto con el botón de comenzar la partida. De esta forma, con este botón podrá dejar de jugar si no quiere.|

### **HU-(ISSUE#36): Expulsar a otro jugador** ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/36))  
| Como creador quiero poder expulsar a cualquier jugador que yo quiera antes de comenzar la partida. |  
|-----|  
| ![](https://i.imgur.com/1IMZJXC.jpeg) |  
| Mientras se espera a que se unan el número de jugadores necesarios para que el creador de la partida pueda arrancar esta, estará disponible un botón a la derecha de cada jugador para expulsarlo de la partida. Esta función solo estará para el creador de la partida. |

### HU-(ISSUE#37): Visualizar partidas jugadas ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/37))
| Como jugador quiero visualizar el listado de partidas que he jugado para saber qué partidas he jugado. |  
|-----|  
| ![](https://i.imgur.com/l5mU0Wg.jpeg) |  
| Para la implementación de esta funcionalidad, en el menú principal superior de la pantalla habrá una sección de “partidas jugadas”. En ella, cada jugador podrá ver un listado con las partidas que en el pasado ha jugado y creado. Cada casilla de cada partida incluirá un número identificador de dicha partida y una etiqueta para saber si el jugador la jugó o la creó. |

### HU-(ISSUE#38): Visualizar partidas activas en el momento ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/38))
| Como jugador quiero visualizar el listado de partidas creadas en ese momento para poder unirme a la partida que quiera. |  
|-----|  
| ![](https://i.imgur.com/DfUBzKR.png) |  
| Cada jugador podrá ver un listado de todas las partidas creadas actualmente en la pantalla principal del juego y podrá elegir a cuál unirse pulsando sobre la fila que contendrá toda la información de la partida. El jugador no podrá unirse a una partida ya comenzada o que haya llegado al máximo número de jugadores posible. |

### HU-(ISSUE#39): Salir de la partida ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/39))  
| Como jugador quiero salir de la partida cuando quiera para poder dejar de jugar. |  
|-----|  
| ![](https://i.imgur.com/z6YDgx9.jpeg) |  
| Una vez se esté en la pantalla de juego, cada jugador tendrá disponible un botón para abandonar la sesión de la partida. Si un jugador abandonase una partida de solo 2 jugadores, esta acabaría automáticamente; mientras que si es de más de 2 jugadores continuaría eliminando de la partida al usuario que se ha salido. No obstante, si el jugador que sale de la partida es el creador de esta, la partida acabará para todos los demás jugadores. |

### HU-(ISSUE#40): Ver tiempo transcurrido ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/40))
| Como jugador quiero poder ver cuánto tiempo ha transcurrido en la partida. |  
|-----|  
| ![](https://i.imgur.com/6bIQJc6.jpeg) |  
| En cualquier modo de juego existirá un contador en la parte superior de la pantalla para poder saber cuánto tiempo lleva desarrollándose la partida. Este contador incluirá la información de horas, minutos y segundos. |

### HU-(ISSUE#41): Ver tiempo restante del turno ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/41))
| Como jugador quiero poder ver el tiempo restante en mi turno. |  
|-----|  
| ![](https://i.imgur.com/LF2Zz9m.jpeg) |  
| En multijugador, cada jugador podrá ver durante su turno cuánto tiempo le queda restante para actuar (en segundos). Si este tiempo termina antes de que el jugador juegue sus cartas, perderá la partida automáticamente. |

### HU-(ISSUE#42): Usar cartas ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/42)) 
| Como jugador quiero poder usar las cartas de mi mano libremente. |  
|-----|  
| ![](https://i.imgur.com/1R30ooz.jpeg) |  
| Al inicio de la fase de acción, cada jugador podrá (según el orden dado) hacer click en una de las cartas de su mano y luego en una de las posiciones que aparecen resaltadas en el tablero. Antes de colocarla en el tablero puede pulsar otra carta en la mano para colocar esta en vez de la anteriormente seleccionada (en caso de que el jugador se hubiera confundido al seleccionar la carta, o simplemente haya decidido jugar otra mejor). Una vez colocada en el tablero, no podrá cambiarla de posición ni poner una carta distinta en su lugar. |

### HU-(ISSUE#43): Usar energías ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/43))
| Como jugador quiero poder utilizar la energía libremente cuando sea posible. |  
|-----|  
| ![](https://i.imgur.com/tUBuJ6S.jpeg) |  
| Durante el turno de un jugador, este podrá pulsar su carta de energía. Al hacerlo, si su energía es mayor que 0, se desplegará un menú con los cuatro power-ups del juego (acelerón, frenazo, marcha atrás y gas extra). Al seleccionarlo, hará uso de dicho power-up y bajará en 1 el número de energía que tuviese. En el modo cooperativo existe también un quinto power-up (salto del compañero). |

### HU-(ISSUE#44): Controlar partidas ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/44))
| Como administrador quiero ver el listado de partidas en curso para poder controlar el juego. |  
|-----|  
| ![](https://i.imgur.com/DBbd4io.jpeg) |  
| Un usuario con autoridad de administrador podrá acceder mediante el menú principal superior de la pantalla a una sección de “partidas en curso”. En ella, podrá ver un listado con las partidas que se están jugando en este momento. Cada casilla de cada partida incluirá un número identificador e información del nombre del jugador que ha creado la partida y pulsando sobre la partida le aparecerá un menú parecido al del lobby antes de la partida donde verá a los jugadores que hay en ella. |

### HU-(ISSUE#204): Enviar solicitud de amistad ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/204))
| Como jugador quiero enviar una solicitud de amistad a otro jugador para hacernos amigos. |  
|-----|  
| ![Mandar invitación de amistad drawio (3)](https://imgur.com/Pjy8oxQ.jpeg) |  
| Como jugador tendré acceso a una sección donde poder mandar solicitudes de amistad a otros jugadores. Una vez escriba el nombre del jugador al que quiero enviar una solicitud, el usuario hará click en el botón de enviar para que la solicitud le llegué al jugador determinado. |

### HU-(ISSUE#205): Gestionar invitaciones de amistad ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/205))
| Como jugador podré gestionar las invitaciones de amistad para aceptar o denegar estas solicitudes. |  
|-----|  
| ![Aceptar solicitud de amistad drawio](https://i.imgur.com/bJAaNtl.jpeg) |  
| Como jugador tendré acceso a un apartado donde ver las invitaciones que otros usuarios me han enviado para crear una relación de amistad. Estas solicitudes podrán ser aceptadas para que ambos jugadores se conviertan en amigos o denegadas. |

### HU-(ISSUE#201): Gestionar amistades ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/201))
| Como jugador quiero gestionar mis amistades para controlar con que usuarios mantengo una relación de amistad. |  
|-----|  
| ![Gestionar amistades drawio](https://i.imgur.com/gvfZYl3.jpeg) |  
| Como jugador tendré acceso a un apartado donde poder gestionar las amistades con otros usuarios. En esta sección podré ver con qué usuarios mantengo una amistad y también tendré la opción de dejar de ser amigo de un usuario determinado. |

### HU-(ISSUE#200): Amigos actuales en línea en la página de inicio ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/200))
| Como jugador quiero ver mis amigos que están en línea para saber si están conectados. |  
|-----|  
| ![Ver amigos online drawio](https://i.imgur.com/R2CS7M2.jpeg) |  
| Como jugador podré ver qué usuarios, con los que tenga una relación de amistad, están conectados en ese momento. Esto se mostrará en la página de inicio del juego, junto al listado de partidas. |

### HU-(ISSUE#203): Edición del perfil personal ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/203))
| Como jugador podré editar mi perfil de usuario para cambiar mis datos personales. |  
|-----|  
| ![Edición del perfil personal drawio (1)](https://i.imgur.com/CycutsJ.jpeg) |  
| Como jugador tendré acceso a una sección para editar mis datos personales como mi nombre de usuario y contraseña. |

### HU-(ISSUE#55): Logros ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/55))
| Como jugador podré obtener logros. |  
|-----|  
| ![Visualizar logros](https://i.imgur.com/JaNuQjGh.jpeg) |  
| Como jugador tendré acceso a una sección para visualizar los logros que he obtenido al jugar. |

### HU-(ISSUE#269): Módulo estadístico ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/269))
| Como jugador podré visualizar estadísticas. |  
|-----|  
| ![Visualizar estadísticas](https://i.imgur.com/anbZe8Mh.jpeg) |  
| Como jugador tendré acceso a una sección para visualizar estadísticas del juego, con datos como número de partidas ganadas y jugadas (tanto mías como globales), rankings de jugadores, etc. |

### HU-(ISSUE#274): Visualización de contrincantes ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/274))
| Como jugador podré ver a todos mis contrincantes |  
|-----|  
| ![Visualizar oponentes](https://i.imgur.com/XieZsvth.jpeg) |  
| Como jugador quiero tener en todo momento las manos y energías de todos los jugadores, además de poder ver automáticamente al jugador al cual le toque jugar.|

### HU-(ISSUE#275): Entrar como espectador ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/275))
| Como jugador, podré ver partidas en las que yo no sea jugador |  
|-----|  
| ![Visualizar partidas](https://i.imgur.com/psmoyrih.jpeg) |  
| Como jugador quiero poder unirme como espectador a aquellas partidas a las que he sido invitado, aquellas partidas públicas en las que todos los jugadores sean mis amigos, o aquellas partidas en las que he perdido pero siguen en curso. |

### HU-(ISSUE#304): Enviar invitaciones a partidas privadas ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/304))
| Como jugador, podré enviar invitaciones a mis amigos para crear partidas privadas |  
|-----|  
| ![Invitaciones a partidas](https://imgur.com/mWp9lUh.jpeg) |  
| Como jugador quiero poder crear partidas privadas para que solo pueda jugar con los amigos que seleccione. Esta funcionalidad se implementará en el formulario de creación de partidas, de tal forma que la partida será privada si se eligen amigos en la lista de invitaciones. Para ello, habrá un cuadro en que se desplegará la lista de amigos del usuario actual para que este eliga a quienes quiere invitar a la partida. Solo los amigos invitados podrán acceder a la partida como jugadores, si esta no ha empezado, o como espectadores, si la partida ya ha comenzado. |

### HU-(ISSUE#276): Chatear en la partida ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/276))
| Como jugador podré hablar con mis oponentes |  
|-----|  
| ![Chatear online](https://i.imgur.com/dCQhcOyh.jpeg) |  
| Como jugador quiero poder hablar con todas las personas de una partida, bien sean aliadas o contrincantes. |

### HU-(ISSUE#279): Visualización de victoria ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/279))
| Como jugador podré ver cuando he ganado |  
|-----|  
| ![Victoria](https://i.imgur.com/zauLfBjh.jpeg) |  
| Como jugador quiero saber de manera interactiva cuando he ganado. |

### HU-(ISSUE#277): Visualización de derrota ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/277))
| Como jugador podré ver cuando he perdido |  
|-----|  
| ![Derrota](https://i.imgur.com/ah210Jkh.jpeg) |  
| Como jugador quiero saber de manera interactiva cuando he perdido. |

### HU-(ISSUE#278): Filtración de partidas ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/278))
| Como jugador podré ver que tipo de partidas hay |  
|-----|  
| ![Filtros](https://i.imgur.com/L8w75wYh.jpeg) |  
| Como jugador quiero saber, mediante una serie de filtros predefinidos, las partidas que existen. |

### HU-(ISSUE#280): Entrar en partida ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/280))
| Como jugador quiero entrar una partida |  
|-----|  
| ![Join](https://i.imgur.com/1ONIl6Fh.jpeg) |  
| Como jugador poder unirme a las partidas visualizadas que aún no hayan empezado. |

### HU-(ISSUE#281): Visualizar partida actual ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/281))
| Como jugador quiero ver mi partida actual |  
|-----|  
| ![Jugar partida](https://i.imgur.com/Ln5ME7Ih.jpeg) |  
| Como jugador quiero ver la partida en la que estoy jugando de forma interactiva y todos sus datos. |

### HU-(ISSUE#291): Cambiar cartas de la mano inicial ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/291)
| Como jugador quiero cambiar las cartas de mi mano inicial para intentar conseguir mejores cartas |  
|-----|  
| ![Cambiar cartas de la mano inical](https://imgur.com/cni2BBd.jpeg) |  
| Como jugador quiero tener la opción de poder cambiar 1 vez durante la primera ronda de la partida mi mano inicial de cartas. De esta forma, aparecerá un mensaje de notificación al jugador para que sepa que puede realizar esta acción, la cual se ejecutará una vez se clique sobre el mazo. |

### HU-(ISSUE#285): Administrar usuarios ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/285))
| Como administrador quiero poder gestionar a todos los usuarios |  
|-----|  
| ![Administrar partida](https://i.imgur.com/MQimyokh.jpeg) |  
| Como administrador quiero poder consultar, añadir, editar y borrar perfiles de mi sistema. |

### HU-(ISSUE#305): Registrar usuario ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/305))
| Como jugador quiero poder registrarme en el sistema |  
|-----|  
| ![Registrar usuario](https://imgur.com/DoHL7hk.jpeg) |  
| Como jugador quiero poder registrarme como usuario para poder acceder a la aplicación. |

### HU-(ISSUE#286): Iniciar sesión ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/286))
| Como jugador quiero poder iniciar sesión |  
|-----|  
| ![Iniciar sesión](https://i.imgur.com/mcJsEbrh.jpeg) |  
| Como jugador quiero que todos mis datos estén recogidos en una cuenta, y para acceder, tenga que entrar con un usuario y su contraseña. |

### HU-(ISSUE#287): Cerrar sesión ([Enlace a la Issue asociada a la historia de usuario](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/issues/287))
| Como jugador quiero poder cerrar sesión |  
|-----|  
| ![Cerrar sesión](https://i.imgur.com/K6n8WVq.jpeg) |  
| Como jugador quiero que mi sesión de usuario se cierre cuando le dé al botón de cerrar sesión, para mantener la seguridad de mi cuenta. |

## Diagrama conceptual del sistema

![](https://i.imgur.com/c2FWr92h.jpg)


## Reglas de Negocio

### R1 – _Login_ obligatorio
Es necesario iniciar sesión para jugar.

### R2 – Mínimo dos jugadores en multijugador
Cuando se trata de crear una partida en multijugador, debe de haberse unido al menos otro jugador para empezarla. También, si durante una partida ya empezada hay dos jugadores y uno de ellos se sale, la partida terminaría como victoria para el contrario.

### R3 – Solo se puede entrar en partidas sin empezar e incompletas
Si en la lista de partidas hay alguna que haya empezado y/o cuyo número de jugadores haya llegado al máximo, el jugador no podrá unirse a dicha partida.

### R4 – Creador de la partida
Si el creador se sale de la sala de espera de la partida, automáticamente esta se elimina y todos los jugadores que estaban esperando vuelven a la pantalla de inicio. No obstante, si el creador sale durante el desarrollo de la partida, esta sigue jugándose sin él.

### R5 – No más de una partida simultánea
Un jugador no puede estar jugando en dos partidas distintas al mismo tiempo.

### R6 – Tiempo límite
Cada turno no puede durar más de un tiempo límite (1 minuto). Si el jugador no ha actuado en ese tiempo, perderá automáticamente la partida.

### R7 - Colocación de cartas
En el primer turno, cada jugador colocará una sola carta. Durante el resto de la partida, colocarán dos por turno. Una vez colocadas, el jugador no podrá cambiarlas de lugar y terminará su turno. Además, las cartas no pueden ser colocadas en cualquier lugar: deben de continuar el camino del propio jugador.

### R8 – Energía límite
Cada partida comienza con 3 contadores de energía para cada jugador. Cada vez que se usa un _power-up_, desciende en 1 el número de contadores. Si se gastan los 3 contadores, no podrá usarse ningún _power-up_ durante el resto de la partida.

### R9 - Chat público
Durante la partida existe la posibilidad de enviar comentarios para aquellos usuarios que estén jugando o sean espectadores de la partida.

### R10 - Invitaciones a partida privadas
Una partida creada con invitaciones a usuarios amigos, es una partida privada y solo podrán jugar aquellos usuarios invitados. Asimismo, ningún usuario no invitado podrá acceder como espectador a esta, excepto si es el usuario administrador.

### R11 - Modo de partida Cooperativo
Las partidas en modo cooperativo requieren de al menos 3 jugadores para poder comenzar.

### R12 - Utlizar energía "Jump Teammate"
En las partidas en modo cooperativo, los jugadores de un mismo equipo puede saltar 1 sola carta de línea de sus compañeros. No está permitido que un jugador se salte a sí mismo.
