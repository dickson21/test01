
% mvn test
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-surefire-plugin:3.6.0:test (default-test) on project hello-world-demo: 
The used JUnit Version 3.8.1 is not supported anymore. 
Please update to version 4.12+ -> [Help 1]

% mvn test
% mvn test -Dtest=AppTest
% mvn test -Dtest=AppTest#test01
[INFO] Running com.javadevmap.demo.hello_world_demo.AppTest
test01(): ...

Ref:
JUnit (legacy)
https://mvnrepository.com/artifact/junit/junit

JUnit Jupiter API
https://mvnrepository.com/artifact/org.junit.jupiter/junit-jupiter-api