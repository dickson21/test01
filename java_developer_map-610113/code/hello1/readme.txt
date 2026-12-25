Subject : Hello1 project
Date : 2019-07-13
Author : Dickson.Cheng
Status : OK


/* Create Project */
01# Create project :
File > Project > Spring > Spring Starter Project

02# Setting
Output : jar
Version : 2.5.3
Dependencies : web

03# Edit pom.xml
add web dependency

/* Run */
./>mvn spring-boot:run


  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 :: Spring Boot ::        (v2.1.6.RELEASE)

2021-03-20 18:23:37.349  INFO 14000 --- [           main] com.example.hello.Hello1Application      : Starting Hello1Application on DESKTOP-0U53RO6 with PID 14000 (C:\myprogram\java\java_developer_map_61011\code\hello1\target\classes started by dickson.cheng in C:\myprogram\java\java_developer_map_61011\code\hello1)
2021-03-20 18:23:37.349  INFO 14000 --- [           main] com.example.hello.Hello1Application      : No active profile set, falling back to default profiles: default
2021-03-20 18:23:37.958  INFO 14000 --- [           main] com.example.hello.Hello1Application      : Started Hello1Application in 1.093 seconds (JVM running for 8.415)
HelloApplication() : Hello World



/* Q & A */
/*********/
Q01# pom.xml error ?
Ans :
Version = 2.5.3 to 1.5.2
Reason :
2.5.x for Jave 9+ (not install)
1.5.x for Java 8+ (installed)
