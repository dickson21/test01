Subject : Hello1 project
Date : 20261026
Author : Dickson.Cheng
Status : OK
Setup:
- jdk@8
- springboot@2.7.18
Comment:
- springboot test conflict surefire



% mvn spring-boot:run //HelloApplication() : Hello World
% mvn test //OK-no test run 
% mvn test -Dtest=AppTest01 //NotOK
% mvn test -Dtest=AppTest01#test01 //NotOK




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
