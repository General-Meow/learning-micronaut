## Learning Micronaut

- This project was init using micronaut cli
  - The cli was installed using homebrew `brew install --cask micronaut-projects/tap/micronaut`
  - You can also install it via sdkman `curl -s https://get.sdkman.io | /opt/homebrew/bin/bash` (`/opt/homebrew/bin/bash` was needed as it requires at least bash v4, you can install new bash in that location using `brew install bash`)
- You can also use [Micronaut Launch](https://micronaut.io/launch/) to create projects lisk start.spring.io
- create the project with: `mn create-app com.paulhoang.learning-micronaut --build=maven --lang=java`
- ensure you've setup intellij to be able to build your micronaut project
  - In the settings ensure that in `Build, Execution, Deployment -> Build Tools -> Maven -> Runner` that the `Delegate IDE build/run actions to maven` is `ENABLED`
  - In the settings, ensure that in `Build, Execution, Deployment -> compiler -> annotation processors` that `Enable annotation processing` is also `ENABLED`
- There are sub projects in this project under the `sub-projects` directory, these demonstrate other features of micronaut
- if you want to use graalvm, you will need to install the graalvm with `sdk install java 25.0.5.1-graal`
- to build the app for graalvm use `mvn package -Dpackaging=native-image`
- configuration values can be placed into objects just like spring, by using the `@ConfigurationProperty(...)` annotation.
  - You must ensure that all the properties of the class have getters and setters otherwise the values won't be set
- You can use `@EachProperty` on a configuration class if you want to get multiple configs for a set of the same properties using a name
```properties
stadium.oldtrafford.city=Manchester
stadium.oldtrafford.size=60000
stadium.emirates.city=London
stadium.emirates.size=60000
```
- the code to retrieve it

```java
@EachProperty("stadium")
class Stadium {
    String name; //this will hold oldtrafford or emirates
    String city;
    Long size;
}

class Test {
    @Test
    void test() {
      ApplicationContext ctx = ApplicationContext.run(items);
      Stadium oldtraffordConfiguration = ctx.getBean(StadiumConfiguration.class, Qualifiers.byName("oldtrafford"));
      Stadium emiratesConfiguration = ctx.getBean(StadiumConfiguration.class, Qualifiers.byName("emirates"));
    }
}
```

### subprojects
- initial-project: project that shows a basic controller and test
- micronaut-guide: goes over `scopes`, `injection`, `configuration`, `management`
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

- You can create a web project by adding the `views-thymeleaf` feature in micronaut launcher
- You'll need to define `html` files in the views package in `resources`
  - Then reference the file by returning a `ModelAndView` type in the controller

```java
import java.net.http.HttpResponse;

@Get
HttpResponse<?> index(HttpRequest<?> request) {
  Map<String, Object> model = new HashMap<>();
  model.put("messageForView", "hello!");
  //add values into the model for the html file to reference.
  Object body = new ModelAndView("viewFile.html", model);
  return HttpResponse.ok(body);
}
```
```html
<!DOCTYPE html>
<html lang="en" xmlns:th="http://www.thymeleaf.org">
<body>
<h1 th:text="${messageForView}"></h1>
</body>
</html>
```
- you can start up a basic web server to display static page with the tool: `jwebserver`, it will allow you to navigate your local directory for html files to load.
  - start it up and load the `static/cors-example.html` and you'll see in the web console that the js that tries to load contents from the micronaut service is being denied because of cors not being setup
  - to start it on a different port use `jwebserver -p xxxx`
- To enable cors, its simply done via configuration properties `micronaut.server.cors.enabled=true`
  - this setting sets cors globally
  - it's better to also configure a list of allowed hosts that can access your content, this is done using the property: `micronaut.server.cors.configurations.ui.allowed-origins[0]=http://xxxxx:port`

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
- accessible if you add the management dependency in your pom.xml
``` xml
    <dependency>
      <groupId>io.micronaut</groupId>
      <artifactId>micronaut-management</artifactId>
      <scope>compile</scope>
    </dependency>
```
- You can change the base uri from which all the management endpoints are based off by adding the configuration: `endpoints.all.path`
  - `endpoints.all.path` by default is mapped to `/`
  - `endpoints.all.path` if set, requires a preceeding and trailing `/` e.g. `endpoints.all.path=/blah/`
  - 
- the refresh endpoint is accessible on `POST localhost:8080/refresh`
- the health endpoint is accessible on `GET localhost:8080/health`