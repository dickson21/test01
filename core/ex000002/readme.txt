Status : OK


/* Create Project */
01# Create project :
File > Project > Spring > Spring Starter Project

02# Setting
Output : jar
Version : 1.5.3
Dependencies : web

03# Edit pom.xml
add web dependency

/* Run */
Microsoft Windows [Version 10.0.19042.867]
(c) 2020 Microsoft Corporation. All rights reserved.

C:\myprogram\java\java_developer_map_61011\code\hello2>mvn spring-boot:run
[INFO] Scanning for projects...
[INFO]
[INFO] -------------------------< com.example:hello2 >-------------------------
[INFO] Building hello2 0.0.1-SNAPSHOT
[INFO] --------------------------------[ jar ]---------------------------------
[INFO]
[INFO] >>> spring-boot-maven-plugin:1.5.21.RELEASE:run (default-cli) > test-compile @ hello2 >>>
[INFO]
[INFO] --- maven-resources-plugin:2.7:resources (default-resources) @ hello2 ---
[INFO] Using 'UTF-8' encoding to copy filtered resources.
[INFO] Copying 2 resources
[INFO] Copying 0 resource
[INFO]
[INFO] --- maven-compiler-plugin:3.1:compile (default-compile) @ hello2 ---
[INFO] Nothing to compile - all classes are up to date
[INFO]
[INFO] --- maven-resources-plugin:2.7:testResources (default-testResources) @ hello2 ---
[INFO] Using 'UTF-8' encoding to copy filtered resources.
[INFO] skip non existing resourceDirectory C:\myprogram\java\java_developer_map_61011\code\hello2\src\test\resources
[INFO]
[INFO] --- maven-compiler-plugin:3.1:testCompile (default-testCompile) @ hello2 ---
[INFO] Nothing to compile - all classes are up to date
[INFO]
[INFO] <<< spring-boot-maven-plugin:1.5.21.RELEASE:run (default-cli) < test-compile @ hello2 <<<
[INFO]
[INFO]
[INFO] --- spring-boot-maven-plugin:1.5.21.RELEASE:run (default-cli) @ hello2 ---

  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 :: Spring Boot ::       (v1.5.21.RELEASE)

2021-03-20 18:28:31.800  INFO 12600 --- [           main] com.example.hello.Hello2Application      : Starting Hello2Application on DESKTOP-0U53RO6 with PID 12600 (C:\myprogram\java\java_developer_map_61011\code\hello2\target\classes started by dickson.cheng in C:\myprogram\java\java_developer_map_61011\code\hello2)
2021-03-20 18:28:31.800  INFO 12600 --- [           main] com.example.hello.Hello2Application      : No active profile set, falling back to default profiles: default
2021-03-20 18:28:31.847  INFO 12600 --- [           main] ationConfigEmbeddedWebApplicationContext : Refreshing org.springframework.boot.context.embedded.AnnotationConfigEmbeddedWebApplicationContext@642e3570: startup date [Sat Mar 20 18:28:31 CST 2021]; root of context hierarchy
2021-03-20 18:28:33.019  INFO 12600 --- [           main] s.b.c.e.t.TomcatEmbeddedServletContainer : Tomcat initialized with port(s): 18088 (http)
2021-03-20 18:28:33.050  INFO 12600 --- [           main] o.apache.catalina.core.StandardService   : Starting service [Tomcat]
2021-03-20 18:28:33.050  INFO 12600 --- [           main] org.apache.catalina.core.StandardEngine  : Starting Servlet Engine: Apache Tomcat/8.5.40
2021-03-20 18:28:33.159  INFO 12600 --- [ost-startStop-1] o.a.c.c.C.[Tomcat].[localhost].[/]       : Initializing Spring embedded WebApplicationContext
2021-03-20 18:28:33.159  INFO 12600 --- [ost-startStop-1] o.s.web.context.ContextLoader            : Root WebApplicationContext: initialization completed in 1312 ms
2021-03-20 18:28:33.269  INFO 12600 --- [ost-startStop-1] o.s.b.w.servlet.ServletRegistrationBean  : Mapping servlet: 'dispatcherServlet' to [/]
2021-03-20 18:28:33.269  INFO 12600 --- [ost-startStop-1] o.s.b.w.servlet.FilterRegistrationBean   : Mapping filter: 'characterEncodingFilter' to: [/*]
2021-03-20 18:28:33.284  INFO 12600 --- [ost-startStop-1] o.s.b.w.servlet.FilterRegistrationBean   : Mapping filter: 'hiddenHttpMethodFilter' to: [/*]
2021-03-20 18:28:33.284  INFO 12600 --- [ost-startStop-1] o.s.b.w.servlet.FilterRegistrationBean   : Mapping filter: 'httpPutFormContentFilter' to: [/*]
2021-03-20 18:28:33.284  INFO 12600 --- [ost-startStop-1] o.s.b.w.servlet.FilterRegistrationBean   : Mapping filter: 'requestContextFilter' to: [/*]
2021-03-20 18:28:33.503  INFO 12600 --- [           main] s.w.s.m.m.a.RequestMappingHandlerAdapter : Looking for @ControllerAdvice: org.springframework.boot.context.embedded.AnnotationConfigEmbeddedWebApplicationContext@642e3570: startup date [Sat Mar 20 18:28:31 CST 2021]; root of context hierarchy
2021-03-20 18:28:33.565  INFO 12600 --- [           main] s.w.s.m.m.a.RequestMappingHandlerMapping : Mapped "{[/error]}" onto public org.springframework.http.ResponseEntity<java.util.Map<java.lang.String, java.lang.Object>> org.springframework.boot.autoconfigure.web.BasicErrorController.error(javax.servlet.http.HttpServletRequest)
2021-03-20 18:28:33.565  INFO 12600 --- [           main] s.w.s.m.m.a.RequestMappingHandlerMapping : Mapped "{[/error],produces=[text/html]}" onto public org.springframework.web.servlet.ModelAndView org.springframework.boot.autoconfigure.web.BasicErrorController.errorHtml(javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse)
2021-03-20 18:28:33.597  INFO 12600 --- [           main] o.s.w.s.handler.SimpleUrlHandlerMapping  : Mapped URL path [/webjars/**] onto handler of type [class org.springframework.web.servlet.resource.ResourceHttpRequestHandler]
2021-03-20 18:28:33.597  INFO 12600 --- [           main] o.s.w.s.handler.SimpleUrlHandlerMapping  : Mapped URL path [/**] onto handler of type [class org.springframework.web.servlet.resource.ResourceHttpRequestHandler]
2021-03-20 18:28:33.644  INFO 12600 --- [           main] o.s.w.s.handler.SimpleUrlHandlerMapping  : Mapped URL path [/**/favicon.ico] onto handler of type [class org.springframework.web.servlet.resource.ResourceHttpRequestHandler]
2021-03-20 18:28:33.769  INFO 12600 --- [           main] o.s.j.e.a.AnnotationMBeanExporter        : Registering beans for JMX exposure on startup
2021-03-20 18:28:33.815  INFO 12600 --- [           main] s.b.c.e.t.TomcatEmbeddedServletContainer : Tomcat started on port(s): 18088 (http)
2021-03-20 18:28:33.815  INFO 12600 --- [           main] com.example.hello.Hello2Application      : Started Hello2Application in 2.437 seconds (JVM running for 5.256)
Hello2 spring boot application

% curl localhost:18088
{"timestamp":1793173430962,"status":404,"error":"Not Found","message":"No message available","path":"/"}
% 
