## Learning Micronaut

- This project was init using micronaut cli
  - The cli was installed using homebrew `brew install --cask micronaut-projects/tap/micronaut`
  - You can also install it via sdkman `curl -s https://get.sdkman.io | /opt/homebrew/bin/bash` (`/opt/homebrew/bin/bash` was needed as it requires at least bash v4, you can install new bash in that location using `brew install bash`)
- create the project with: `mn create-app com.paulhoang.learning-micronaut --build=maven --lang=java`
- ensure you've setup intellij to be able to build your micronaut project
  - In the settings ensure that in `Build, Execution, Deployment -> Build Tools -> Maven -> Runner` that the `Delegate IDE build/run actions to maven` is `ENABLED`
  - In the settings, ensure that in `Build, Execution, Deployment -> compiler -> annotation processors` that `Enable annotation processing` is also `ENABLED`
- There are sub projects in this project under the `sub-projects` directory, these demonstrate other features of micronaut
- if you want to use graalvm, you will need to install the graalvm with `sdk install java 25.0.5.1-graal`
- to build the app for graalvm use `mvn package -Dpackaging=native-image`

### subprojects
- initial-project: project that shows a basic controller and test
- micronaut-guide: goes over `scopes`, `injection`
  - built using the following
```
mn create-app com.paulhoang.micronaut-guide \
    --features=management,validation,junit-params \
    --build=maven \
    --lang=java \
    --test=junit
```

### Controllers

- `@Controller(path)` is the class level annotation for controllers
- ensure that the path begins with `/` otherwise your tests might not work properly
- Methods can be annotated with the following, they all can take a string for the path which will be appended to the class level controller path
  - `@Get`
  - `@Delete`
  - `@Post`
  - `@Patch`
  - `@Put`
- Controller methods return content type  `application/json` by default, if you want to return something else use `@Produces` annotation
  - e.g. `@Produces(MediaType.TEXT_PLAIN)`

```java
@Controller("hello")
public class HelloController {
    @Get
    @Produces(MediaType.TEXT_PLAIN)
    public String index() {
        return "Hello World!";
    }
}
```

### Testing

- use `@MicronautTest` as the class level testing annotation
- use `@Inject` and `@Client("/")` on a `HttpClient` to inject a client to enable http calls to your controllers

```java
@MicronautTest // 
public class HelloControllerTest {
    @Inject
    @Client("/")  // 
    HttpClient client;
    @Test
    public void testHello() {
        HttpRequest<?> request = HttpRequest.GET("/hello").accept(MediaType.TEXT_PLAIN);  // 
        String body = client.toBlocking().retrieve(request);
        assertNotNull(body);
        assertEquals("Hello World", body);
    }
}
```
- you can change the application properties of an application for a test by using the `@Property(name="xxx", value=yyy)` annotation at the class level

### Scopes & Dependency injection
- Injection can be done via constructor injection without the use of the `@Inject` annotation and is based on the Type of the object
- the `@Singleton` class annotation designates a class as a singleton, it ensures that theres only one instance of that type, even if you have multiple different singletons, if they all reference a singleton of the same type, they all get a reference to the same instance
- the `@Prototype` class annotation is used to ensure that any class that is annotated with it, when it is injected as a dependency, a new instance will be created
- the `@RequestScope` gives a been access to the http request, the class must implement the `RequestAware` interface and implement the `void setRequest(HttpRequest<?> request)` method. 
  - Using this scope ensures that a new bean will be created per request
- The `@Refreshable` scope, allows for a bean to be recreated when calling the POST /refresh endpoint  
  - the endpoint is cached, so if you want to refresh multiple times POST with a json body with `{"force" : true}`
- The `@Context` scope ensures that any bean annotated with it will be created at the same time as ApplicationContext.
- `@Infrastructure` creates beans that cannot be overridden or replaced as they are vital for the application
- `@ThreadLocal` associates one instance of that bean to each thread
- Micronaut automatically uses constructor injection without the use of annotations but if you use multiple constructors, you need to annotate one with the annotation `@Inject` from `jakarta.inject`
  - It's recommended to use constructor injection as the constructor shows the classes requirement/dependencies, therefore it's less likely you'll get `NPE's`
- When using field injection, use the `@Inject` annotation from the `jakarta.inject` package NOT THE `javax.inject`
  - In micronaut, field inject works with all access modifiers (private, default, protected and public). However, using private injection requires `reflection` so its recommended to use default access
- For test classes, field injection is used as micronaut does not instantiate the test class, so you can't use constructor injection
- Method injection also requires the method to be annotated with `@Inject`

### management endpoint
- accessible if you add the manangement dependency in your pom.xml
``` xml
    <dependency>
      <groupId>io.micronaut</groupId>
      <artifactId>micronaut-management</artifactId>
      <scope>compile</scope>
    </dependency>
```
- the refresh endpoint is accessible on `POST localhost:8080/refresh`