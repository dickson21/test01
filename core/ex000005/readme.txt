Subject : Hello1 project
Date : 20261026
Author : Dickson.Cheng
Status : OK
Setup:
- jdk@8
- springboot@2.7.18



% mvn spring-boot:run //HelloApplication() : Hello World
% mvn test //NotOK-no test run
% mvn test -Dtest=AppTest02#test01 //NotOK-no test run
% mvn test -Dtest=AppTest01#test01 -DfailNoTests=false
% mvn install -Dmaven.test.skip=true

% mvn -f pom00.xml spring-boot:run //OK
% mvn -f pom00.xml test -Dtest=AppTest01#test01 //NotOK-no test run
% mvn -f pom03.xml test -Dtest=AppTest01#test01 //NotOK-no test run
% mvn -f pom03.xml test -Dtest=AppTest02#test01 //OK-AppTest02:test01
% mvn -f pom03.xml test -Dtest=AppTest01#test01 //OK-AppTest02:test01

//skip test
file = pom.xml 
<properties>
		<skipTests>true</skipTests>
</properties>



/* Q & A */
/*********/
Q01# pom.xml error ?
Ans :
Version = 2.5.3 to 1.5.2
Reason :
2.5.x for Jave 9+ (not install)
1.5.x for Java 8+ (installed)
