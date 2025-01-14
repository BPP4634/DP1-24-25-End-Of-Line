# Documento de diseño del sistema

## Introducción

Nuestro juego End of Line es un gran pasatiempo para el entretenimiento de 1 o más personas. Pueden jugar de 1 a 8 jugadores para ser exactos, y dependiendo de esto tendrá una duración u otra: cuantos menos jugadores menos será el tiempo de juego, especulamos que aproximadamente sea la partida de 4 a 5 minutos si son 2 personas, y aumenta más o menos de 1 a 2 minutos su duración por cada persona que se vaya sumando.
Este juego es una competición entre jugadores constante, cada uno estará intentando bloquear el camino de otro mientras que vigila que cualquier otro no le esté tratando de bloquear al mismo tiempo. La partida finalmente acabará cuando haya una sola línea sin ser cerrada en pie (o se acabe el tablero en caso de jugar en solitario), el cual será el ganador de la partida.

[Enlace al vídeo de explicación de las reglas del juego / partida jugada por el grupo](https://youtu.be/hSw0Kfh81pg?si=GI0vy5hHfHJbSLrc)

## Diagrama(s) UML:
![](https://i.imgur.com/0PWHblu.png)

### Diagrama de Dominio/Diseño
![](https://i.imgur.com/IxxJ7mb.png)

### Diagrama de Capas (incluyendo Controladores, Servicios y Repositorios)

![](https://i.imgur.com/dVWB1jo.png)


## Descomposición del mockups del tablero de juego en componentes

![Descomposición en componentes de la interfaz de la partida](https://i.imgur.com/Kj8OQ8Kh.png)

  - App – Componente principal de la aplicación, la cual proporciona todas las llamadas necesarias, tanto de obtención de datos como de subida de datos, aunque sean sus hijos los que las usen, siendo estas llamadas, para obtener una partida según el id de la partida, obtener un estado según el id del jugador, obtener todas las cartas colocadas dado un id de partida, obtener todas las cartas de una mano dado un id de un jugador, enviar las cartas colocadas en un turno y salir de la partida, todas incluidas en la clase auxiliaryAPICalls
    - (Blanco) PlayerPOV – Vista general de los jugadores, con su energía y cartas en mano e interactuable, gestionando todos los datos correspondientes a las llamadas: **/api/v1/cards/matches/{matchId}/users/{userId}?placed=false**, **/api/v1/states/matches/{matchId}/users/{userId}** y **/api/v1/states/matches/{matchId}/users/{userId}/energy/{energyType}**
    - (Rojo) Board – Zona de visualización de cartas colocadas e interactuable, gestionando tanto la visualización de cartas ya colocadas: **/api/v1/cards/matches/{matchId}/users/{userId}?placed=true**, como la colocación y envío de cartas nuevas **/api/v1/cards/matches/{matchId}/users/{userId}**
    - (Azul) Clock – Pequeño componente para mostrar el tiempo transcurrido en la partida y el tiempo restante del turno del jugador al que le toca mover, tiempos obtenidos a través de las llamadas: **/api/v1/states/matches/{matchId}/users/{userId}**, para el tiempo restante de un turno y **/api/v1/matches/{matchId}** para el tiempo total transcurrido
    - (Amarillo) Chat – Proporciona un chat para la comunicación entre los jugadores de la partida, a través de la llamada **/api/v1/comments/matches/{matchId}**, y permitiendo subir comentarios a través de **/api/v1/comments/matches/{matchId}/users/{userId}**
    - (Verde) PlayerSelection – Permite visualizar a otros jugadores que no sea el jugador al que le toca en el momento, refrescando mediante las mismas rutas que PlayerPOV, en caso necesario
      - (Verde oscuro) SwitchButton – Proporciona un botón de tipo Switch para cambiar entre el modo de visualización automático o manual
    - (Morado) Hint – Muestra una pequeña ayuda cuando el jugador se encuentra atascado y solo puede usar "Reverse" para salvarse
    - (Negro) MatchInfo – Proporciona todos los datos relevantes para la partida, como el turno, la ronda, el orden y los perdedores, datos obtenidos gracias a la ruta **/api/v1/matches/{matchId}**
  - WinnerScreen y LoserScreen - Componentes para la visualización de una pantalla de victoria o derrota respectivamente

## Documentación de las APIs
Se considerará parte del documento de diseño del sistema la documentación generada para las APIs, que debe incluir como mínimo, una descripción general de las distintas APIs/tags  proporcionadas. Una descripción de los distintos endpoints y operaciones soportadas. Y la especificación de las políticas de seguridad especificadas para cada endpoint y operación. Por ejemplo: “la operación POST sobre el endpoint /api/v1/game, debe realizarse por parte de un usuario autenticado como Player”.

Si lo desea puede aplicar la aproximación descrita en https://vmaks.github.io/2020/02/09/how-to-export-swagger-specification-as-html-or-word-document/ para generar una versión en formato Word de la especificación de la API generada por OpenAPI, colgarla en el propio repositorio y enlazarla en esta sección del documento.  En caso contrario debe asegurarse de que la interfaz de la documentación open-api de su aplicación está accesible, funciona correctamente, y está especificada conforme a las directrices descritas arriba.

## Patrones de diseño y arquitectónicos aplicados
En esta sección se especifica el conjunto de patrones de diseño y arquitectónicos aplicados durante el proyecto.

### Patrón: Builder
*Tipo*: de Diseño

*Contexto de Aplicación*

El patrón de diseño Builder ha sido aplicado con el fin de simplificar y aislar la construcción de objetos complejos. De este modo, en el desarrollo de este proyecto se ha utilizado este patrón en 3 ocasiones. En primer lugar, se ha aplicado para la construcción del objeto Match, en concreto, a la hora de solicitar la creación de una nueva partida por parte del usuario. Los elementos asociados a la aplicación de este patrón se encuentran en este [paquete](../../src/main/java/es/us/dp1/l2_03_24_25/endofline/match/builder/). En segundo lugar, se ha empleado además este patrón para la construcción del objeto Card, tanto a la hora de comenzar una partida, ya que en función del número de jugadores se deben construir un número determinado de cartas con unos datos predefinidos, como en el momento de crear nuevas cartas para cargar la mano durante la partida. Asimismo, los elementos asociados a la aplicación de este patrón se encuentran en este [paquete](../../src/main/java/es/us/dp1/l2_03_24_25/endofline/card/builder/). En último lugar, se ha aplicado para la construcción del objeto GlobalStatistics, en concreto, cuando un usuario desea ver las estadísticas globales del juego (partidas jugadas en total, ranking de ganadores, etc.) se contruye el objeto anteiormente mencionado. Los elementos asociados a la aplicación de este patrón se encuentran en este [paquete](../../src/main/java/es/us/dp1/l2_03_24_25/endofline/statistic/builder/).

*Clases o paquetes creados*

Para el caso de la construcción del objeto Match, se ha creado el paquete [builder](../../src/main/java/es/us/dp1/l2_03_24_25/endofline/match/builder/) y las clases [MatchBuilder](../../src/main/java/es/us/dp1/l2_03_24_25/endofline/match/builder/MatchBuilder.java), [MatchBuilderDirector](../../src/main/java/es/us/dp1/l2_03_24_25/endofline/match/builder/MatchBuilderDirector.java) y [AbstractMatchBuilder](../../src/main/java/es/us/dp1/l2_03_24_25/endofline/match/builder/AbstractMatchBuilder.java), junto con la interfaz [InterfaceMatchBuilder](../../src/main/java/es/us/dp1/l2_03_24_25/endofline/match/builder/InterfaceMatchBuilder.java).

Para el caso de la construcción del objeto Card, se ha creado el paquete [builder](../../src/main/java/es/us/dp1/l2_03_24_25/endofline/card/builder/) y las clases [CardBuilder](../../src/main/java/es/us/dp1/l2_03_24_25/endofline/card/builder/CardBuilder.java), [CardBuilderDirector](../../src/main/java/es/us/dp1/l2_03_24_25/endofline/card/builder/CardBuilderDirector.java) y [AbstractCardBuilder](../../src/main/java/es/us/dp1/l2_03_24_25/endofline/card/builder/AbstractCardBuilder.java), junto con la interfaz [InterfaceCardBuilder](../../src/main/java/es/us/dp1/l2_03_24_25/endofline/card/builder/InterfaceCardBuilder.java).

Para el caso de la construcción del objeto GlobalStatistics, se ha creado el paquete [builder](../../src/main/java/es/us/dp1/l2_03_24_25/endofline/statistic/builder/) y las clases [GlobalStatisticsBuilder](../../src/main/java/es/us/dp1/l2_03_24_25/endofline/statistic/builder/GlobalStatisticsBuilder.java), [GlobalStatisticsBuilderDirector](../../src/main/java/es/us/dp1/l2_03_24_25/endofline/statistic/builder/GlobalStatisticsBuilderDirector.java.java) y [AbstractGlobalStatisticsBuilder](../../src/main/java/es/us/dp1/l2_03_24_25/endofline/statistic/builder/AbstractGlobalStatisticsBuilder.java), junto con la interfaz [InterfaceGlobalStatisticsBuilder](../../src/main/java/es/us/dp1/l2_03_24_25/endofline/statistic/builder/InterfaceGlobalStatisticsBuilder.java).

*Ventajas alcanzadas al aplicar el patrón*

Con la aplicación de este patrón diseño se logra aislar la construcción del objeto, permite evitar una secuencia de setters y reutilizar el mismo código de construcción para distintas representaciones del objeto,

### Patrón: Eager/Lazy Loading
*Tipo*: de Diseño

*Contexto de Aplicación*

El patrón de diseño Eager/Lazy Loading ha sido aplicado para mejorar los tiempos de carga de datos. Todas las relaciones están anotadas con el tipo de carga de datos y aquellas que no se ajustan al tipo por defecto son:
- Las relaciones de las entidades Card y State con Match, ya que están configuradas con carga perezosa para evitar extaer todos los datos al instante de la clase Match.
- Las relaciones de la entidad Match con User en lo referido a la lista de players y winners, a fin de que, a la hora de obtener la información de una partida, se notifique si ha ocurrido algún cambio en los jugadores o ganadores de dicha partida.
La aplicación de este patrón se ve reflejada en los paquetes de [user](../../src/main/java/es/us/dp1/l2_03_24_25/endofline/user/), [card](../../src/main/java/es/us/dp1/l2_03_24_25/endofline/card/), [state](../../src/main/java/es/us/dp1/l2_03_24_25/endofline/state/) y [match](../../src/main/java/es/us/dp1/l2_03_24_25/endofline/match/).

*Clases o paquetes creados*

No ha sido necesario crear ningún paquete o clase para la aplicación de este patrón.

*Ventajas alcanzadas al aplicar el patrón*

La aplicación de este patrón ha permitidoo acelerar los tiempos de carga de datos de la aplicación al reducir la cantidad de información que se debe enviar al instante.

### Patrón: Pagination
*Tipo*: de Diseño

*Contexto de Aplicación*

El patrón de diseño de paginación ha sido aplicado en las consultas referidas al listado de usuarios y partidas. Por un lado, en caso de los usuarios, se puede obtener el listado de todos los usuarios con paginación, el listado con paginación de usuarios que han enviado una invitación de amistad a otro usuario y el listado de amigos de un usuario con paginación. La aplicación de este patrón se puede consultar en el paquete asociado a la entidad User, este es [user](../../src/main/java/es/us/dp1/l2_03_24_25/endofline/user/), a la misma vez que también se puede consultar en los paquetes situados en el frotend, [social](../../frontend/src/social/) y [admin](../../frontend/src/admin/). Por un otro, en caso de las partidas se puede obtener el listado de partidas con paginación y ordenadas. Asimimso, la aplicación de este patrón se puede consultar en el paquete asociado a la entidad Match, este es [match](../../src/main/java/es/us/dp1/l2_03_24_25/endofline/match/), a la misma vez que también se puede consultar en el paquete situado en el frotend, [dashboard](../../frontend/src/dashboard/). 

*Clases o paquetes creados*

Para la aplicación de este patrón se ha creado dentro del paquete [util](../../src/main/java/es/us/dp1/l2_03_24_25/endofline/util/), la clase [AuxForPageable](../../src/main/java/es/us/dp1/l2_03_24_25/endofline/util/AuxForPageable.java).

*Ventajas alcanzadas al aplicar el patrón*

Con la aplicación de este patrón se aceleran los tiempos de carga de datos, ya que la información queda dividida en páginas y no se muestra todo el contenido de una sola vez.

# Patrón 1: Eliminación clase Player
Patrón Arquitectónico

La clase Player complicaba muchas funcionalidades, relaciones, obtención de datos.
Por eso **se ha eliminado la clase player** y **todas las relaciones pasan ahora con la clase User**.
Gracias a este cambio, la implementación ha sido mucho más sencilla y el código queda mucho más limpio.

# Patrón 2: Color de cada jugador
Patrón de Diseño

Siendo 8 jugadores el máximo, debíamos saber **que colores elegir para poder distinguirlos** sin apenas dificultad, evitando también un probable problema de epilepsia con estos.
Por eso **se han creado cartas distinguibles** y para el array de jugadores se le ha asignado un array de _color_.
La finalidad es hacer fácil saber quién está jugando y quién ha perdido, ganado, etc.

# Patrón 3: Turnos por cada jugador
Patrón de Diseño

Cada vez que juega un jugador se considera un **turno** distinto. Es decir, no es un turno cada iteración en la que juegan todos los jugadores. Digamos que en este caso, cuando han jugado todos los jugadores una vez, es una **ronda**.
Véase la **clase turn** y cómo sus atributos son los que un **sólo jugador puede tener única y exclusivamente para él**.
Es normal confundirse de términos, mucha gente llama turno a lo que nosotros llamamos ronda, por eso es esencial aclararlos.

# Patrón 4: Creación de Nuevo Match
Patrón Arquitectónico

Al crear una nueva partida solo se deben incluir **3 de los campos que tiene la clase Match originalmente**. Debido a esto y para una mejor y fácil integración así como claridad del código, se ha creado un nuevo objeto CreateMatch dentro de otra carpeta llamada payload en el interior de la carpeta match. 
El código es así mucho más claro y en el caso de modificar algo, mucho más sencillo.

### Decisiones de diseño
En esta sección describiremos las decisiones de diseño que se han tomado a lo largo del desarrollo de la aplicación que vayan más allá de la mera aplicación de patrones de diseño o arquitectónicos.

# Decisión 1: Empezar la partida para los jugadores actuales
Como grupo queremos que el juego no te obligue a estar esperando un tiempo excesivo para hacerlo así más atractivo. Se nos presenta aquí el problema a la hora de empezar una partida.
Comunicándonos entre nosotros llegamos a que había 2 posturas distintas:

**Alternativa 1.a:** Empezar una partida sin estar completa.

*Ventajas:* 

• No forzamos a los jugadores a esperar en el caso de que no entre nadie más por algún motivo.

*Inconvenientes:*

• El creador no ha conseguido su deseo de poder jugar con todas los jugadores que el quería.

**Alternativa 1.b:** Esperar al número de jugadores especificado para comenzar la partida.

*Ventajas:* 

• El creador consigue lo que deseaba y los jugadores se unen a la partida que esperaban jugar.

*Inconvenientes:*

• Si no se une nadie más, es probable que tanto los jugadores como el creador se encuentren impacientes y frustrados.

• Si no se llega al número de jugadores esperados, el creador no tendría otra que eliminar la partida, haciendo una espera innecesaria.

Hemos considerado que la opción a es la más adecuada para el problema, puesto que no queremos en ningún momento aburrir, impacientar, frustrar o disgustar a los jugadores.

# Decisión 2: Datos de la partida finalizada
Como grupos queremos saber que es lo que desea saber el jugador sobre sus anteriores partidas para otorgar una mejor experiencia.
Tras finalizar una partida tenemos dos posibilidades:

**Alternativa 2.a:** Borrarla y modificar única y exclusivamente las estadísticas del jugador.

*Ventajas:* 

• Se ahorra espacio en memoria.

• Es cómodo y rápido.

*Inconvenientes:*

• El jugador no tiene constancia de cuándo o qué ha ganado.

**Alternativa 2.b:** Se definirá como cerrada, declarando su ganador y estando asociada a todos los jugadores partícipes, persistiendo en la base de datos y permitiendo la visualización de todas las partidas jugadas de un jugador.

*Ventajas:* 

• Aporta una mayor y mejor interfaz con el usuario, aportando geniales características que rara vez se ven en juegos.

*Inconvenientes:*

• Mayor uso de memoria.

Aunque difícil la decisión, se optó finalmente por la alternativa b, siendo la que más puede satisfacer lo que un usuario viva dentro de nuestro juego.

# Decisión 3: Visualización del estado de las partidas
Como grupo queremos tener en cuenta las búsquedas de partida por parte de los jugadores. Se nos presenta un problema: ¿Al jugador realmente le interesa ver las partidas que están en ejecución?
Comentamos en su momento esta cuestión y hemos llegado a lo siguiente:

**Alternativa 3.a:** El jugador solo ve las partidas que están esperando (WAITING) a otros jugadores.

*Ventajas:* 

• El jugador solo ve partidas en las que pueda meterse, ahorrando asi tiempo.

• Menor cantidad de partidas entre las que buscar la interesante según el jugador.

*Inconvenientes:*

• El jugador no sabe si hay una partida que le interese entre las que estan siendo jugadas.

• Si los amigos del jugador le comunican a este que ya están en una sala y no le aparece porque ya estaban jugando (imaginemos, para practicar jugadas), este puede creer que hay un fallo en la API.

**Alternativa 3.b:** El jugador también verá las partidas que no han finalizado.

*Ventajas:* 

• Si los amigos del jugador ya han empezado una partida, el lo sabrá, evitando una posible confusión.

*Inconvenientes:*

• Muchas partidas listadas hacen que sea difícil buscar la partida en la que el jugador esta interesado. 

Nos decantamos por la opción b al ser la menos confusa de cara al usuario y para que este tenga un completo conocimiento de todas las partidas en curso.

# Decisión 4: Consecuencias si se acaba el tiempo de turno

Como grupo tenemos la obligación de imponer una consecuencia si un jugador ha agotado su tiempo de turno sin colocar una carta.
Las dos posibles consecuencias que hemos debatido anteriormente son:

**Alternativa 4.a:** El jugador que agota su tiempo de turno pasa este sin colocar nada, continúa jugando en la siguiente.

*Ventajas:* 

• El jugador que agota su tiempo no se agobia si no consigue sacar una jugada.

• Si el jugador que agota su tiempo le ha ocurrido una emergencia que le ha impedido jugar, este se sentirá calmado de que no pasará nada grave.

*Inconvenientes:*

• El resto de jugadores verá injusta la situación.

• El resto de jugadores espera un largo tiempo para una insignificante acción de penalización.

• Si el jugador que agota su tiempo ha dejado encendido su monitor y se ha ido, continuamente el resto de jugadores va a esperar innecesariamente cada vez que le toque a este mencionado, impacientándolos en consecuencia.

**Alternativa 4.b:** El jugador es declarado como perdedor.

*Ventajas:* 

• El resto de jugadores ve una acción justa.

• El tiempo de partida no se prolonga más de lo debido. 

*Inconvenientes:*

• El jugador que agota su tiempo, si ha ocurrido una emergencia que le impedía jugar, verá injusto la acción tomada. 

Nos decantamos por la opción b ya que es mucho más ventajosa para un mayor grupo de jugadores.

# Decisión 5: Clase player
Como grupo tenemos la obligación de crear o asignar una clase que corresponda a las personas que participen en una partida

**Alternativa 5.a:** Se crea una clase Player (Player.java).

*Ventajas:* 

• Se crean clases específicas para quién se una al proyecto tenga una más fácil comprensión de este.

• Distribuye funciones, haciendo que una clase no cargue con todo.

*Inconvenientes:*

• Complicación en la elaboración de código al interrumpir relaciones con otras clases.

• Muchos errores de Compilación al complicar la implementación.

**Alternativa 5.b:** Se usa la clase User previamente creada.

*Ventajas:* 

• El código no tiene tanto conflicto.

• Menos clases que crear o modificar

*Inconvenientes:*

• El código de una clase es muy prolongado

• Menos organización, búsqueda de métodos requiere un poco más de trabajo.

Nos decantamos por la opción b ya que nos facilita la elaboración de código, lo que vemos mucho más primordial que la buena organización de archivos. De todas maneras, si no se tiene una variable que player necesite y User no, no haría falta la creación de esta.

# Decisión 6: Colores de jugadores
Como grupo queremos que los jugadores sepan distinguirse tanto a ellos mismos como al resto de jugadores. Hay varias alternativas que tuvimos en cuenta para el diseño de colores:

**Alternativa 6.a:** 8 colores simples, con colores de línea que queden bien estéticamente con el color de línea.

*Ventajas:* 

• Mayor distinción de jugadores.

• Facilita trabajo a los programadores al coger cartas directamente del juego oficial.

*Inconvenientes:*

• Quién tenga problemas visuales como epilepsia o daltonismo no podría jugar.

**Alternativa 6.b:** Aplicación de símbolos para cada jugador y poner las cartas blancas y negras.

*Ventajas:* 

• Los que tienen problemas como el daltonismo pueden jugar.

*Inconvenientes:*

• Fácil elaboración de cartas para el encargado o encargada de estas.

• Una más difícil distinción de jugadores.

**Alternativa 6.c:** Colorear solo las líneas dejando el fondo de un mismo color visible y no dañino.

*Ventajas:* 

• Los que tienen problemas como la epilepsia pueden jugar.

*Inconvenientes:*

• Fácil elaboración de cartas para el encargado o encargada de estas.

• El daltonismo, un problema aún más abundante, sigue sin poder jugar.

Nos fijamos en que podíamos crear las cartas con el mismo color de fondo y diferente de línea, añadiendo también símbolos para que así tanto el daltónico como el que tiene epilepsia (o derivados) puedan jugar. Es decir, nos decantamos en una laboriosa combinación de las alternativas b y c.

# Decisión 7: Creación de partidas
Como grupo queremos facilitar la elaboración de código. Para la creación de partidas había dos posibilidades:

**Alternativa 7.a:** Todo se hacía en la clase Match.

*Ventajas:* 

• Todo lo relacionado con Match se encontraba en una sola clase, sin necesidad de distribuir, lo que hacía más lógico el código.

*Inconvenientes:*

• Algunas variables en Match no tenían nada que ver una con la otra. Esto acabó en confusión y difícil elaboración de código.

**Alternativa 7.b:** Se creaba una nueva clase createMatch.

*Ventajas:* 

• El código no tiene tanto conflicto.

• Más simplicidad.

*Inconvenientes:*

• Organización de directorios más confusos.

Nos decantamos por la opción b ya que nos facilita la elaboración de código, lo que vemos mucho más primordial que la buena organización de directorios. Las desventajas que tiene la opción a es mucho mayor y más relevantes que la opción b.

# Decisión 8: La clase turno
Como grupo queremos facilitar la elaboración de código. Para el turno de un jugador había dos diferentes opciones:

**Alternativa 8.a:** Se crea una clase Turn (Turn.java).

*Ventajas:* 

• Organización de directorios más lógica.

• Es visible la relación de componentes del mapa conceptual.

*Inconvenientes:*

• Complicación en la elaboración de código de cómo una partida en juego funciona.

• Mucha variable para lo que se buscaba hacer.

**Alternativa 8.b:** Se mete en la clase Match una nueva variable turn.

*Ventajas:* 

• Elaboración del código más simple, fácil.

*Inconvenientes:*

• Muchas componentes del mapa conceptual ya no se ven en los directorios de forma clara.

Al principio no contemplamos la opción b, pero cuándo se fue trabajando en la parte de cómo iba a funcionar una partida. Se vio claramente que sería mucho más fácil trabajar con la opción mencionada antes que con la primera.

# Decisión 9: Card's input
Como grupo queremos eliminar parámetros no usados.

**Alternativa 9.a:** Se deja el parámetro input en el tipo RawCard.

*Ventajas:* 

• Lógica del juego visible por código.

*Inconvenientes:*

• Código innecesario.

**Alternativa 9.b:** Se elimina el parámetro input en el tipo RawCard.

*Ventajas:* 

• No añadir más líneas de código inútiles.

• No confundir a un nuevo programador que se una a la elaboración.

*Inconvenientes:*

• Entrada de la carta aclarada a no ser que sepas leer el giro.

Hemos siempre tenido en la cabeza usar la opción a, pero cuándo se fue trabajando en la parte de cómo iba a funcionar una partida. Se vio claramente que sería innecesario trabajar con esta puesto que la entrada siempre va a ser 2(sur), y lo que cambiaría sería el giro.

# Decisión 10: Objetos distintos en el frontend.
Como grupo queremos simplificar y gestionar el código de una forma rápida pero eficiente. Debido a esto hemos dividido el grupo en dos: frontend y backend. Se ha comparado dos opciones para la división de trabajo:

**Alternativa 10.a:** En el frontend, usar mismos objetos, misma estructura de lo que llega del backend.

*Ventajas:* 

• Usar estructura lógica, comunicación bidireccional frontend-backend más entendible.

*Inconvenientes:*

• Tiempo insuficiente en el tiempo aportado para la elaboración de código, requeriría hacer primero una parte y después otra. Impidiendo la división de trabajo y forzando a necesitar más tiempo al grupo.

**Alternativa 10.b:** En el frontend, usar distintos objetos, misma estructura de lo que llega del backend.

*Ventajas:* 

• Elaboración rápida por permitir división en el trabajo.

• No hay necesidad de una comunicación constante y de gran tamaño.

*Inconvenientes:*

• Modelo conceptual solo aplicable a una parte.

• Confusión para el control de calidad.

Tal y como se ha comentado. Se necesita eficiencia y rapidez, características que aporta la opción b. Y aunque confusa en la estructura, es lo que se busca. Se ha logrado gracias a esta decisión una mejora en simplificación, optimización y facilitación.

# Decisión 11: Refrescar partida.
Como grupo queremos un código optimizado, que funcione fluidamente y con calidad. Para ello se ha tomado dos alternativas en el funcionamiento de una partida.

**Alternativa 11.a:** Refrescar únicamente al detectar un gran cambio en la partida.

*Ventajas:* 

• Mayor fluidez.

• Optimización inteligente.

*Inconvenientes:*

• Si hay un error en la partida, no se podrá saber si hay que calcular de nuevo las cartas de los jugadores ni del tablero

• Mantener actualizaciones parciales específicas puede hacer que el código sea más complejo y difícil de mantener, porque necesitas manejar lógica adicional para diferenciar qué debe refrescarse

**Alternativa 11.b:** Refrescar partida al completo siempre.

*Ventajas:* 

• En caso de añadir nuevas funcionalidades, la implementación de estas no es compleja.

• Errores no persistentes puesto que se verifica una plenitud.

*Inconvenientes:*

• Optimización ineficiente.

• Hay llamadas a cada clase, lo que estropea la experiencia del jugador.

Nos hemos decantado por la a. Confiando en la poca probabilidad de errores en el flujo de datos y en la innecesidad de añadir mas funcionalidades relacionadas a las partidas.

# Decisión 12: Obtención cíclica de datos.
Como grupo queremos un código autorefrescable, que gestione los errores y que no produzca re-renderizaciones extrañas

**Alternativa 12.a:** Utilizar useIntervalFetchState

*Ventajas:* 

• Mayor simpleza, debido a que es un código que ya estaba hecho

*Inconvenientes:*

• Solo permite hacer llamadas concretas, usando estados de errores concretos y sin personalización

• Al establecer el tiempo entre llamadas, por ejemplo 5 segundos, esta función no obtiene los datos inicialmente y luego espera 5 segundos, sino que, espera 5 segundos inicialmente y luego obtiene los datos

• Produce re-renderizaciones extrañas y poco controlables, lo cual repercute en los hijos de los componentes 

**Alternativa 12.b:** Implementar una nueva función (useEnhancedInterval)

*Ventajas:* 

• Se produce la mínima cantidad de refrescos necesarios

• Permite la gestión simple de peticiones en conjunto (una tras otra)

• Ocurre una carga instantánea nada más llamar a la función

• Legibiliza más el código y delega responsabilidades

*Inconvenientes:*

• Necesidad de implementación desde 0

• Refactorización de todo el código del frontend

Nos hemos decantado por la opción b, ya que ofrece una mejor manera de trabajar, mucho más controlada y sobre todo, rápida, comparada con la opción a.

# Decisión 13: Colocación de cartas fuera de plazo.
Necesitábamos saber si, una vez se acabe el tiempo, las cartas colocadas que no se han llegado a enviar, debían de persistir en el tablero o no, ya que esta persona ya ha perdido.

**Alternativa 13.a:** Sí persistir

*Ventajas:* 

• Se aplica la norma de _Carta en la mesa pesa_ tal y como ocurre en la vida real

*Inconvenientes:*

• Produce una complicación del código ya que el backend, además de gestionar el temporizador del turno, debe establecer un temporizador para poder recibir estas cartas fuera de plazo

**Alternativa 13.b:** No persistir

*Ventajas:* 

• El cambio de turnos es mucho más fluido ya que el backend no tiene que esperar a una llamada del frontend

*Inconvenientes:*

• A ciertos jugadores les puede parecer injusto

Nos hemos decantado por la opción a, ya que ofrece una versión más realista, y aunque complica el código en cierta manera, mejora la calidad del juego en cierta manera.

# Decisión 14: Utilización de energías guiada.
Teníamos que decidirnos la manera en la que íbamos a gestionar las energías inválidas y/o automáticas. Ya que, por ejemplo, la energía de saltar al compañero, la podíamos hacer de manera automática o manual, o la energía de marcha atrás, la cual solo se podría usar en caso de que la penúltima carta tuviera salidas válidas o que si el jugador la seleccionaba, perdiera automáticamente.

**Alternativa 14.a:** No ayudar al jugador

*Ventajas:* 

• Versión más realista

• Mayor simpleza del código en el frontend

*Inconvenientes:*

• Se pueden producir derrotas inesperadas

**Alternativa 14.b:** Guiar al jugador

*Ventajas:* 

• El jugador nunca podrá perder instantáneamente por usar incorrectamente una energía

• Interacción mucho más sencilla para jugadores novatos

*Inconvenientes:*

• A ciertos jugadores les puede parecer injusto

• No se asemeja a la realidad

Nos hemos decantado por la opción b, ya que mejora la experiencia de juego para aquellas personas "casuals", y da un mayor juego a la hora de la partida.

## Refactorizaciones aplicadas

### Refactorización 1: 
En esta refactorización eliminamos toda lógica compleja de llamadas a la API, para simplificarlo en la clase auxiliaryAPICalls, de esta manera, se tiene un control absoluto de los mensajes de error
#### Estado inicial del código
```
const response = await fetch("/api/v1/states/matches/" + matchId + "/users/" + currentUser.id + "/energy/" + energyType, {
    method: "PATCH",
    headers: {
        "Content-Type": "application/json",
        Authorization: `Bearer ${jwt}`,
        Accept: "application/json"
    },
})

if (response.status !== 200) {
    window.alert("Something wrong happened when patching energy");
} 
``` 


#### Estado del código refactorizado

```
makeEnergyMessage(match, "JUMP_TEAMMATE").catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true)});
```
#### Problema que nos hizo realizar la refactorización
_Todas las clases que hacían llamadas eran muy largas y el código era muy complejo de arreglar_
#### Ventajas que presenta la nueva versión del código respecto de la versión original
_Ahora podemos establecer mensajes personalizados, y ver exactamente qué llamada se ejecuta cuando, además de haber reducido mucho las líneas de código_

### Refactorización 2: 
En esta refactorización hemos unificado toda la gestión de errores por parte del frontend, de tal manera que, aquellas funciones que devuelvan error, se gestionarán de manera simple
#### Estado inicial del código
```
setMessage(null);
await fetch("/api/v1/matches/" + matchToJoin.id + "/users/" + actualUser.id + "?filter=join", {
    headers: {
        "Content-Type": "application/json",
        Authorization: `Bearer ${jwt}`,
        Accept: "application/json"
    },
    method: "POST"
}).then(function (response) {
    if (response.status === 200) {
        const matchJSON = response.json();
        matchJSON.then((matchJoined) => {
            navigate("/lobby/" + matchJoined.id, { 
                state: {
                    match: matchJoined
                }
            })
        })
        return matchJSON;
    } else {
        //TODO: hay que hacer que los errores se muestren por pantalla
        return Promise.reject("Invalid join to match")
    }
}).catch((error) => {
    setMessage(error);
});
``` 


#### Estado del código refactorizado

```
setMessage(null);
const matchJSON = joinMatch(matchToJoin.id, actualUser.id)
matchJSON.then((matchJoined) => {
    navigate("/lobby/" + matchJoined.id, { 
        state: {
            match: matchJoined
        }
    })
}).catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true)});
```
#### Problema que nos hizo realizar la refactorización
_Al igual que antes, el código mezclaba la lógica de la propia clase, junto con la lógica de erores, lo que emborronaba el código innecesariamente_
#### Ventajas que presenta la nueva versión del código respecto de la versión original
_Ahora podemos hacer cambios mucho más rápidos y la lógica del código no se mezcla con la dificultad de la gestión de peticiones_

### Refactorización 3: 
En esta refactorización hemos unificado todas las uris del proyecto, ya que no mantenían un estilo unificado
#### Estado inicial del código
```
@DeleteMapping(value = "/exit")
public void deletePlayerInMatch() {
    User playerToExit = userService.findCurrentUser();
    Optional<Match> match = matchService.findCurrentMatchOfPlayer(playerToExit);
    matchService.removePlayerFromMatch(match, playerToExit, playerToExit);
}
``` 


#### Estado del código refactorizado

```
@DeleteMapping(value = "/{matchId}/users/{userId}")
public ResponseEntity<MessageResponse> deletePlayerFromMatch(@PathVariable("matchId") Integer matchId,
        @PathVariable("userId") Integer userId) {
    Match match = matchService.findMatchById(matchId);
    User playerToRemove = userService.findUserById(userId);
    User actualPlayer = userService.findCurrentUser();
    if (!match.getPlayers().contains(playerToRemove)) {
        throw new LessThanZeroMatch("The players is not in the match");
    }
    matchService.removePlayerFromMatch(match, playerToRemove, actualPlayer);
    return new ResponseEntity<>(new MessageResponse("Player deleted from match!"), HttpStatus.OK);
}
```
#### Problema que nos hizo realizar la refactorización
_No sabíamos crear nuevas rutas, ya que teníamos dudas sobre qué parámetros incluir_
#### Ventajas que presenta la nueva versión del código respecto de la versión original
_Ahora las rutas son mucho más intuitivas y todas hacen referencia a entidades, además de incluir querys_

### Refactorización 4:

En esta refactorización hemos simplicado la creación de los objetos Card, en concreto, la creación de las cartas de inicio que deben estar colocadas al comenzar una partida.

#### Estado inicial del código

A continuación se muestra el esta inicial del método initialCards en la clase CardService:

```
@Transactional
    public void initialCards(Match match, List<User> players) {
        Integer numPlayers = players.size();
        RawCard initial = rawCardRepository.findById(9).get();
        LocalDateTime actualDateTime = LocalDateTime.now();
        switch (numPlayers) {
            //TODO: case 1 no existe, solo está para pruebas
            case 1:
                cardRepository.save(new Card(match, players.get(0), 3, 3, 0, initial, actualDateTime));
                break;
            case 2:
                cardRepository.save(new Card(match, players.get(0), 3, 2, 0, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(1), 3, 4, 0, initial, actualDateTime));
                break;
            case 3:
                cardRepository.save(new Card(match, players.get(0), 3, 2, 3, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(1), 3, 4, 1, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(2), 2, 3, 0, initial, actualDateTime));
                break;
            case 4:
                cardRepository.save(new Card(match, players.get(0), 4, 3, 3, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(1), 4, 5, 1, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(2), 3, 4, 0, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(3), 5, 4, 2, initial, actualDateTime));
                break;
            case 5:
                cardRepository.save(new Card(match, players.get(0), 3, 3, 0, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(1), 3, 5, 0, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(2), 5, 3, 2, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(3), 5, 5, 2, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(4), 4, 6, 1, initial, actualDateTime));
                break;
            case 6:
                cardRepository.save(new Card(match, players.get(0), 5, 3, 3, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(1), 4, 4, 0, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(2), 4, 6, 0, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(3), 6, 4, 2, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(4), 6, 6, 2, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(5), 5, 7, 1, initial, actualDateTime));
                break;
            case 7:
                cardRepository.save(new Card(match, players.get(0), 5, 4, 3, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(1), 3, 4, 0, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(2), 3, 6, 0, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(3), 4, 7, 1, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(4), 6, 7, 1, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(5), 7, 6, 2, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(6), 7, 4, 2, initial, actualDateTime));
                break;
            case 8:
                cardRepository.save(new Card(match, players.get(0), 7, 4, 3, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(1), 5, 4, 3, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(2), 4, 5, 0, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(3), 4, 7, 0, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(4), 5, 8, 1, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(5), 7, 8, 1, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(6), 8, 7, 2, initial, actualDateTime));
                cardRepository.save(new Card(match, players.get(7), 8, 5, 2, initial, actualDateTime));
                break;
        }
    }
```

#### Estado del código refactorizado

A continuación se muestra el resultado de la refactorización en la clase CardService:

```
@Transactional
    public void initialCards(Match match, List<User> players) {
        Integer numPlayers = players.size();
        RawCard initial = rawCardRepository.findById(9).get();
        cardRepository
                .saveAll(builder.getBuilder().withMatch(match).withRawCard(initial).buildBoard(numPlayers, players));
    }
```

Y aquí se muestra como la creación de las cartas iniciales fue delegada de esta manera en CardBuilder:

```
@Override
    public List<Card> buildBoard(Integer numPlayers, List<User> players) {
        List<Card> cartasIniciales = new ArrayList<>();
        List<List<Integer>> allPositions = INITIAL_POSITIONS.get(numPlayers);
        for (int i = 0; i < numPlayers; i++) {
            Card card = new Card();
            card.setMatch(match);
            card.setPlayer(players.get(i));
            card.setPlacedDate(LocalDateTime.now());
            card.setRawCard(rawCard);
            placeCard(card, allPositions, i);
            cartasIniciales.add(card);
        }
        return cartasIniciales;
    }
    
    private final List<List<List<Integer>>> INITIAL_POSITIONS = List.of(
        List.of(),
        List.of(List.of(3,3,0)),
        List.of(List.of(3,2,0), List.of(3,4,0)),
        List.of(List.of(2,3,0), List.of(3,2,3), List.of(3,4,1)),
        List.of(List.of(3,4,0), List.of(4,3,3), List.of(4,5,1), List.of(5,4,2)),
        List.of(List.of(3,3,0), List.of(3,5,0), List.of(5,3,2), List.of(5,5,2), List.of(4,6,1)),
        List.of(List.of(4,4,0), List.of(4,6,0), List.of(5,7,1), List.of(6,4,2), List.of(6,6,2), List.of(5,3,3)),
        List.of(List.of(5,4,3), List.of(3,4,0), List.of(3,6,0), List.of(4,7,1), List.of(6,7,1), List.of(7,6,2), List.of(7,4,2)),
        List.of(List.of(5,4,3), List.of(4,5,0), List.of(4,7,0), List.of(5,8,1), List.of(7,8,1), List.of(8,7,2), List.of(8,5,2), List.of(7,4,3))
    );

    private void placeCard(Card card, List<List<Integer>> allPositions, Integer i) {
        List<Integer> position = allPositions.get(i);
        card.setY(position.get(0));
        card.setX(position.get(1));
        card.setRotation(position.get(2));
    }
```
#### Problema que nos hizo realizar la refactorización
_La longitud del código anterior hacía que fuese muy poco eficiente y repetitivo_
#### Ventajas que presenta la nueva versión del código respecto de la versión original
_Ahora el código es mucho más sencillo y fácil de mantener a la vez que se ha logrado extraer de la clase CardService la construcción de las cartas de inicio_
