# END OF LINE
Game based on the movie Tron, where you need to be the last man standing as to get the victory.

## Running End of line backend locally
End of line is a [Spring Boot](https://spring.io/guides/gs/spring-boot) application built using [Maven](https://spring.io/guides/gs/maven/). You can build a jar file and run it from the command line:


```
git clone https://github.com/gii-is-DP1/DP1-2024-2025--l2-03.git
cd dp1-2024-2025--l2-03
./mvnw package
java -jar target/*.jar
```

You can then access petclinic backend here: [http://localhost:8080/](http://localhost:8080/swagger-ui/index.html)



Or you can run it from Maven directly using the Spring Boot Maven plugin. If you do this it will pick up changes that you make in the project immediately (changes to Java source files require a compile as well - most people use an IDE for this):

```
./mvnw spring-boot:run
```
## Database configuration

In its default configuration, End of line uses an in-memory database (H2) which
gets populated at startup with data. The INSERTs are specified in the file data.sql.

## Working with React End of line in your IDE

### Prerequisites
The following items should be installed in your system:
* Java 17 or newer.
* Node.js 18 or newer.
* git command line tool (https://help.github.com/articles/set-up-git)
* Your preferred IDE 
  * Eclipse with the m2e plugin. Note: when m2e is available, there is an m2 icon in `Help -> About` dialog. If m2e is
  not there, just follow the install process here: https://www.eclipse.org/m2e/
  * [Spring Tools Suite](https://spring.io/tools) (STS)
  * IntelliJ IDEA
  * [VS Code](https://code.visualstudio.com)

### Steps:

1) On the command line
```
git clone https://github.com/gii-is-DP1/DP1-2024-2025--l2-03.git
```
2) Inside Eclipse or STS
```
File -> Import -> Maven -> Existing Maven project
```

Then either build on the command line `./mvnw generate-resources` or using the Eclipse launcher (right click on project and `Run As -> Maven install`) to generate the css. Run the application main method by right clicking on it and choosing `Run As -> Java Application`.

3) Inside IntelliJ IDEA

In the main menu, choose `File -> Open` and select the Petclinic [pom.xml](pom.xml). Click on the `Open` button.

CSS files are generated from the Maven build. You can either build them on the command line `./mvnw generate-resources`
or right click on the `spring-endofline` project then `Maven -> Generates sources and Update Folders`.

A run configuration named `GameApplication` should have been created for you if you're using a recent Ultimate
version. Otherwise, run the application by right clicking on the `GameApplication` main class and choosing
`Run 'GameApplication'`.

4) Navigate to End of Line
Visit [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html) in your browser.


## Looking for something in particular?

|Spring Boot Configuration | Class or Java property files  |
|--------------------------|---|
|The Main Class | [GameApplication](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/blob/main/src/main/java/es/us/dp1/l2_03_24_25/endofline/GameApplication.java) |
|Properties Files | [application.properties](https://github.com/gii-is-DP1/DP1-2024-2025--l2-03/blob/main/src/main/resources/application.properties) |


## Starting the frontend

The Spring End of line is implemented with a React frontend in the folder named "frontend".
You can start the development server to see frontend using the command (maybe you should use the command npm insall prior to this):
```
npm start
```
You can then access the End of line frontend at [http://localhost:3000](http://localhost:3000)
