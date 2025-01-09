# Documento de diseño del sistema

_Esta es una plantilla que sirve como guía para realizar este entregable. Por favor, mantén las mismas secciones y los contenidos que se indican para poder hacer su revisión más ágil._ 

## Introducción

_En esta sección debes describir de manera general cual es la funcionalidad del proyecto a rasgos generales. ¿Qué valor puede aportar? ¿Qué objetivos pretendemos alcanzar con su implementación? ¿Cuántos jugadores pueden intervenir en una partida como máximo y como mínimo? ¿Cómo se desarrolla normalmente una partida?¿Cuánto suelen durar?¿Cuando termina la partida?¿Cuantos puntos gana cada jugador o cual es el criterio para elegir al vencedor?_

[Enlace al vídeo de explicación de las reglas del juego / partida jugada por el grupo](http://youtube.com)

## Diagrama(s) UML:
![](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/blob/main/docs/diagrams/DP1_UML_Actualizado.png)

### Diagrama de Dominio/Diseño
![](https://i.imgur.com/j3xYDw2h.jpg)

### Diagrama de Capas (incluyendo Controladores, Servicios y Repositorios)

![](https://i.imgur.com/pv8XIerh.jpg)


## Descomposición del mockups del tablero de juego en componentes

En esta sección procesaremos el mockup del tablero de juego (o los mockups si el tablero cambia en las distintas fases del juego). Etiquetaremos las zonas de cada una de las pantallas para identificar componentes a implementar. Para cada mockup se especificará el árbol de jerarquía de componentes, así como, para cada componente el estado que necesita mantener, las llamadas a la API que debe realizar y los parámetros de configuración global que consideramos que necesita usar cada componente concreto. 
Por ejemplo, para la pantalla de visualización de métricas del usuario en un hipotético módulo de juego social:

![Descomposición en componentes de la interfaz de estadísticas](https://github.com/gii-is-DP1/react-petclinic/assets/756431/12b36c37-39ed-422e-b8d9-56c94753cbdc)

  - App – Componente principal de la aplicación
    - $\color{orange}{\textsf{NavBar – Barra de navegación lateral}}$
      - $\color{darkred}{\textsf{[ NavButton ]. Muestra un botón de navegación con un icono asociado.}}$
    - $\color{darkblue}{\textsf{UserNotificationArea – Área de notificaciones e identificación del usuario actual}}$
    - $\color{blue}{\textsf{MetricsBar – En este componente se muestran las métricas principales del juego. Se mostrarán 4 métricas: partidas jugadas, puntos logrados, tiempo total, y cartas jugadas.}}$
      - $\color{darkgreen}{\textsf{[ MetricWell ] – Proporciona el valor y el incremento semanal de una métrica concreta. }}$
    - $\color{purple}{\textsf{GamesEvolutionChart – Muestra la tendencia de evolución en ellos últimos 4 meses en cuanto a partida jugadas, ganadas, perdidas y abandonadas.}}$
    - $\color{yellow}{\textsf{PopularCardsChart – Muestra la proporción de las N (parámetro de configuración) cartas más jugadas en el juego por el jugador.}}$
    - $\color{red}{\textsf{FrequentCoPlayersTable – Muestra los jugadores  con los que más se  ha jugado (de M en M donde M es un parámetro definido por la configuración del componente). Concretamente, se mostrarán la el nombre, la fecha de la última partida, la localización del jugador el porcentaje de partidas jugadas por ambos en las que el usuario ha ganado y si el jugador es amigo o no del usuario.}}$

## Documentación de las APIs
Se considerará parte del documento de diseño del sistema la documentación generada para las APIs, que debe incluir como mínimo, una descripción general de las distintas APIs/tags  proporcionadas. Una descripción de los distintos endpoints y operaciones soportadas. Y la especificación de las políticas de seguridad especificadas para cada endpoint y operación. Por ejemplo: “la operación POST sobre el endpoint /api/v1/game, debe realizarse por parte de un usuario autenticado como Player”.

Si lo desea puede aplicar la aproximación descrita en https://vmaks.github.io/2020/02/09/how-to-export-swagger-specification-as-html-or-word-document/ para generar una versión en formato Word de la especificación de la API generada por OpenAPI, colgarla en el propio repositorio y enlazarla en esta sección del documento.  En caso contrario debe asegurarse de que la interfaz de la documentación open-api de su aplicación está accesible, funciona correctamente, y está especificada conforme a las directrices descritas arriba.

### Patrones de diseño y arquitectónicos aplicados
En esta sección especificaremos que cambios hemos ido implementando en nuestro código a lo largo de su elaboración.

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

**Alternativa 3.a:** El jugador solo ve las partidas que están ESPERANDO a otros jugadores.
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

**Alternativa 10.a:** Refrescar cartas.
*Ventajas:* 
• Mayor fluidez.
• Optimización inteligente.
*Inconvenientes:*
• Si una carta se renderiza incorrectamente (por un error en el flujo o en los datos), el problema puede persistir porque no hay una actualización completa para corregirlo
• Mantener actualizaciones parciales específicas puede hacer que el código sea más complejo y difícil de mantener, porque necesitas manejar lógica adicional para diferenciar qué debe refrescarse
**Alternativa 10.b:** Refrescar partida al completo.
*Ventajas:* 
• En caso de añadir nuevas funcionalidades, la implementación de estas no es compleja.
• Errores no persistentes puesto que se verifica una plenitud.
*Inconvenientes:*
• Optimización ineficiente.
• Hay llamadas a cada clase, lo que estropea la experiencia del jugador.

Nos hemos decantado por la a. Confiando en la poca probabilidad de errores en el flujo de datos y en la innecesidad de añadir mas funcionalidades relacionadas a las partidas.


## Refactorizaciones aplicadas

Si ha hecho refactorizaciones en su código, puede documentarlas usando el siguiente formato:

### Refactorización X: 
En esta refactorización añadimos un mapa de parámtros a la partida para ayudar a personalizar la información precalculada de la que partimos en cada fase del juego.
#### Estado inicial del código
```Java 
class Animal
{
}
``` 
_Puedes añadir información sobre el lenguaje concreto en el que está escrito el código para habilitar el coloreado de sintaxis tal y como se especifica en [este tutorial](https://docs.github.com/es/get-started/writing-on-github/working-with-advanced-formatting/creating-and-highlighting-code-blocks)_

#### Estado del código refactorizado

```
código fuente en java, jsx o javascript
```
#### Problema que nos hizo realizar la refactorización
_Ej: Era difícil añadir información para implementar la lógica de negocio en cada una de las fases del juego (en nuestro caso varía bastante)_
#### Ventajas que presenta la nueva versión del código respecto de la versión original
_Ej: Ahora podemos añadir arbitrariamente los datos que nos hagan falta al contexto de la partida para que sea más sencillo llevar a cabo los turnos y jugadas_
